package blocksworld;

import java.util.*;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import bwmodel.BWStateBuilder;
import cp.*;
import modelling.*;

/**
 * Interface de la démo CSP : résout le monde des blocs avec le solveur
 * HeuristicMACSolver, affiche la solution à droite et la reconstruit
 * bloc par bloc à gauche.
 *
 * @author Moali & Talamalek
 */
public class CSPUI implements UI {

    /** Nombre de blocs. */
    private static final int NB_BLOCS = BWHome.N;

    /** La fenêtre principale. */
    private BWHome home;

    /** Liste déroulante des contraintes à utiliser. */
    private JComboBox<String> listeContraintes = new JComboBox<>(new String[] {
            "Régulière",
            "Croissante",
            "Régulière + croissante",
            "Une pile + régulière",
            "Une pile + croissante",
            "Alternée + croissante" });

    /**
     * Construit l'interface CSP.
     *
     * @param home la fenêtre principale
     */
    public CSPUI(BWHome home) {
        this.home = home;
    }

    /**
     * Retourne la liste déroulante des contraintes.
     *
     * @return la liste déroulante
     */
    @Override
    public JComponent extra() {
        return listeContraintes;
    }

    /**
     * Le bouton « Calculer » est inutile ici : tout se fait avec « Générer ».
     *
     * @return toujours false
     */
    @Override
    public boolean canRun() {
        return false;
    }

    /**
     * Prépare l'écran CSP : titres, texte du bouton et message.
     */
    @Override
    public void open() {
        home.titleL.setText("Construction pas à pas");
        home.titleR.setText("Solution du solveur");
        home.bRun.setText("(inutile ici)");
        home.log("Choisis les contraintes puis clique sur « Générer ».");
    }

    /**
     * Ne fait rien : le bouton « Calculer » est désactivé pour cette démo.
     */
    @Override
    public void compute() {
    }

    /**
     * Résout le problème avec les contraintes choisies, affiche la solution
     * à droite et prépare sa construction bloc par bloc.
     */
    @Override
    public void generate() {
        BWVars vars = home.vars;
        int choix = listeContraintes.getSelectedIndex();
        home.log("Résolution (" + listeContraintes.getSelectedItem() + ")...");

        // contraintes de base + celles choisies
        Set<Constraint> contraintes = new HashSet<>(new BWConsts(vars).getConstraints());
        if (choix == 0) {
            contraintes.addAll(new RegularConsts(vars).getConstraints());
        } else if (choix == 1) {
            contraintes.addAll(new IncreasingConsts(vars).getConstraints());
        } else if (choix == 2) {
            contraintes.addAll(new RegularConsts(vars).getConstraints());
            contraintes.addAll(new IncreasingConsts(vars).getConstraints());
        } else if (choix == 3) {
            contraintes.addAll(new OnePileConsts(vars).getConstraints());
            contraintes.addAll(new RegularConsts(vars).getConstraints());
        } else if (choix == 4) {
            contraintes.addAll(new OnePileConsts(vars).getConstraints());
            contraintes.addAll(new IncreasingConsts(vars).getConstraints());
        } else {
            contraintes.addAll(new AlternatingConsts(vars).getConstraints());
            contraintes.addAll(new IncreasingConsts(vars).getConstraints());
        }

        Solver solveur = new HeuristicMACSolver(vars.getVariables(), contraintes, new NbConstraintsVariableHeuristic(contraintes, true),new RandomValueHeuristic(new Random()));
        Map<Variable, Object> solution = solveur.solve();

        if (solution == null) {
            home.log("Aucune solution.");
            return;
        }
        home.compR.setState(home.conv.makeBWState(solution));

        // profondeur de chaque bloc = nombre de blocs en dessous de lui
        int[] profondeur = new int[NB_BLOCS];
        for (int indexBloc = 0; indexBloc < NB_BLOCS; indexBloc++) {
            int blocCourant = indexBloc;
            int dessous = (Integer) solution.get(vars.on(blocCourant));
            // Tant que le bloc est sur un autre bloc, on descend et on compte
            while (dessous >= 0 && profondeur[indexBloc] < NB_BLOCS) {
                profondeur[indexBloc]++;  // on a un bloc en dessous de plus
                blocCourant = dessous;    // on descend au bloc du dessous
                dessous = (Integer) solution.get(vars.on(blocCourant)); // et on regarde en dessous de lui
            }
        }

        // Trier les blocs par profondeur 
        // ordre de construction : les blocs du bas d'abord
        List<Integer> ordre = new ArrayList<>();
        for (int niveau = 0; niveau < NB_BLOCS; niveau++) {
            for (int indexBloc = 0; indexBloc < NB_BLOCS; indexBloc++) {
                if (profondeur[indexBloc] == niveau) {
                    ordre.add(indexBloc);
                }
            }
        }

        // Générer une image par bloc posé
        home.frames = new ArrayList<>();
        home.texts = new ArrayList<>();
        for (int nbPoses = 0; nbPoses <= ordre.size(); nbPoses++) {

            // Créer un builder vide
            BWStateBuilder<Integer> constructeur = BWStateBuilder.makeBuilder(NB_BLOCS);
            // Poser les nbPoses premiers blocs de l'ordre
            for (int i = 0; i < nbPoses; i++) {
                int bloc = ordre.get(i);
                int dessous = (Integer) solution.get(vars.on(bloc));
                if (dessous >= 0) {
                    constructeur.setOn(bloc, dessous);// le bloc est sur un autre bloc
                }
                // Si dessous < 0, le bloc est sur la table : on ne fait rien
            }

            // Ajouter l'image de cette étape
            home.frames.add(constructeur.getState());

            // Ajouter le texte de cette étape (sauf pour l'étape 0)
            if (nbPoses > 0) {
                int bloc = ordre.get(nbPoses - 1);
                int dessous = (Integer) solution.get(vars.on(bloc));
                if (dessous >= 0) {
                    home.texts.add("Bloc " + bloc + " posé sur le bloc " + dessous);
                } else {
                    home.texts.add("Bloc " + bloc + " posé sur la table");
                }
            }
        }
        home.idx = 0;
        home.compL.setState(home.frames.get(0));
        home.log("Solution trouvée. Clique sur « Étape suivante ».");
    }
}