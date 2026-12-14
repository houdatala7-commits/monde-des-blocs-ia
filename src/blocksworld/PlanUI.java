package blocksworld;

import java.util.*;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import modelling.Variable;
import planning.*;

/**
 * Interface de la démo de planification : tire un état final aléatoire,
 * calcule un plan avec le planificateur choisi, puis le montre étape par étape.
 *
 * @author Moali & Talamalek
 */
public class PlanUI implements UI {

    /** Nombre de blocs. */
    private static final int NB_BLOCS = BWHome.N;

    /** La fenêtre principale. */
    private BWHome home;

    /** Générateur de nombres aléatoires. */
    private Random hasard = new Random();

    /** Liste déroulante des planificateurs. */
    private JComboBox<String> listePlanificateurs = new JComboBox<>(new String[] {"BFS", "DFS", "Dijkstra", "A* (nulle)", "A* (H1)", "A* (H2)" });

    /** État final tiré au hasard (null tant qu'on n'a pas cliqué sur « Générer »). */
    private Map<Variable, Object> etatFinal;

    /**
     * Construit l'interface de planification.
     *
     * @param home la fenêtre principale
     */
    public PlanUI(BWHome home) {
        this.home = home;
    }

    /**
     * Retourne la liste déroulante des planificateurs.
     *
     * @return la liste déroulante
     */
    @Override
    public JComponent extra() {
        return listePlanificateurs;
    }

    /**
     * Le calcul n'est possible qu'après avoir généré un état final.
     *
     * @return true si un état final existe, false sinon
     */
    @Override
    public boolean canRun() {
        return etatFinal != null;
    }

    /**
     * Prépare l'écran de planification : titres, texte du bouton et message.
     */
    @Override
    public void open() {
        etatFinal = null;
        home.titleL.setText("État courant (tour 0-1-2-3-4)");
        home.titleR.setText("État final aléatoire");
        home.bRun.setText("Calculer le plan");
        home.log("Clique sur « Générer », choisis un planificateur, puis « Calculer le plan ».");
    }

    /**
     * Tire un état final aléatoire et l'affiche à droite.
     */
    @Override
    public void generate() {
        List<List<Integer>> piles = bwgeneratordemo.Demo.getState(hasard);
        etatFinal = home.vars.getState(piles);// convertit en instanciation
        home.compR.setState(home.conv.makeBWState(etatFinal));// affiche à droite
        home.log("Nouvel état final : " + piles);
    }

    /**
     * Calcule le plan avec le planificateur choisi et prépare une image et
     * un texte par étape.
     */
    @Override
    public void compute() {
        BWVars vars = home.vars;
        Map<Variable, Object> etatInitial = home.initState;

        /** 
         * Préparation du but :
         * relations « bloc sur bloc » du but, utilisées par les heuristiques
         * 
        */
        Map<Variable, Object> relationsBut = new HashMap<>();
        for (int indexBloc = 0; indexBloc < NB_BLOCS; indexBloc++) {
            int dessous = (Integer) etatFinal.get(vars.on(indexBloc));
            if (dessous >= 0) {
                relationsBut.put(vars.on(indexBloc), dessous);
            }
        }

        Goal but = new ButBlocs(etatFinal);
        Set<Action> actions = new BWActs(vars).getActions();
        int choix = listePlanificateurs.getSelectedIndex();
        home.log("Calcul du plan (" + listePlanificateurs.getSelectedItem() + ")...");

        List<Action> plan = null;
        int nbNoeuds = 0;
        long debut = System.currentTimeMillis();

        if (choix == 0) {
            BFSPlanner planificateur = new BFSPlanner(etatInitial, actions, but);
            planificateur.activateNodeCount(true);
            plan = planificateur.plan();
            nbNoeuds = planificateur.getExploredNodes();
        } else if (choix == 1) {
            DFSPlanner planificateur = new DFSPlanner(etatInitial, actions, but);
            planificateur.activateNodeCount(true);
            plan = planificateur.plan();
            nbNoeuds = planificateur.getExploredNodes();
        } else if (choix == 2) {
            DijkstraPlanner planificateur = new DijkstraPlanner(etatInitial, actions, but);
            planificateur.activateNodeCount(true);
            plan = planificateur.plan();
            nbNoeuds = planificateur.getExploredNodes();
        } else {
            Heuristic heuristique;
            if (choix == 3) {
                heuristique = new NullHeuristic();
            } else if (choix == 4) {
                heuristique = new MisplacedBHeuristic(vars, relationsBut);
            } else {
                heuristique = new MisplacedSHeuristic(vars, relationsBut);
            }
            AStarPlanner planificateur = new AStarPlanner(etatInitial, actions, but, heuristique);
            planificateur.activateNodeCount(true);
            plan = planificateur.plan();
            nbNoeuds = planificateur.getExploredNodes();
        }
        long duree = System.currentTimeMillis() - debut;

        if (plan == null) {
            home.log("Aucun plan.");
            return;
        }

        // une image par étape du plan
        home.frames = new ArrayList<>();
        home.texts = new ArrayList<>();
        Map<Variable, Object> etatCourant = etatInitial;
        home.frames.add(home.conv.makeBWState(etatCourant));
        for (Action action : plan) {
            Map<Variable, Object> etatSuivant = action.successor(etatCourant);
            home.texts.add(decrireDeplacement(etatCourant, etatSuivant));
            home.frames.add(home.conv.makeBWState(etatSuivant));
            etatCourant = etatSuivant;
        }
        home.idx = 0;
        home.log("Plan de " + plan.size() + " actions, " + nbNoeuds + " noeuds, "
                + duree + " ms. Clique sur « Étape suivante ».");
        home.refresh();
    }

    /**
     * Décrit le déplacement entre deux états : cherche le bloc qui a changé de place.
     *
     * @param avant l'état avant l'action
     * @param apres l'état après l'action
     * @return une phrase décrivant le déplacement
     */
    private String decrireDeplacement(Map<Variable, Object> avant, Map<Variable, Object> apres) {
        for (int indexBloc = 0; indexBloc < NB_BLOCS; indexBloc++) {
            Object ancienne = avant.get(home.vars.on(indexBloc));
            Object nouvelle = apres.get(home.vars.on(indexBloc));
            if (!ancienne.equals(nouvelle)) {
                int destination = (Integer) nouvelle;
                if (destination >= 0) {
                    return "Bloc " + indexBloc + " déplacé sur le bloc " + destination;
                }
                return "Bloc " + indexBloc + " déplacé sur la table (pile " + (-destination - 1) + ")";
            }
        }
        return "?";
    }

    /**
     * But : chaque bloc est sur le même bloc que dans l'état final (ou sur la
     * table s'il y est), sans tenir compte du numéro de pile.
     */
    private class ButBlocs implements Goal {

        /** L'état final à atteindre. */
        private Map<Variable, Object> etatFinal;

        /**
         * Construit le but.
         *
         * @param etatFinal l'état final à atteindre
         */
        public ButBlocs(Map<Variable, Object> etatFinal) {
            this.etatFinal = etatFinal;
        }

        /**
         * Vérifie si un état atteint le but.
         *
         * @param etat l'état à vérifier
         * @return true si chaque bloc est au bon endroit, false sinon
         */
        @Override
        public boolean isSatisfiedBy(Map<Variable, Object> etat) {
            for (int indexBloc = 0; indexBloc < NB_BLOCS; indexBloc++) {
                int voulu = (Integer) etatFinal.get(home.vars.on(indexBloc));
                int actuel = (Integer) etat.get(home.vars.on(indexBloc));
                // Si le bloc doit être sur un autre bloc, il doit y être exactement
                if (voulu >= 0 && voulu != actuel) {
                    return false;
                }
                // Si le bloc doit être sur la table (voulu < 0), 
                // il doit être sur la table (actuel < 0)
                if (voulu < 0 && actuel >= 0) {
                    return false;
                }
            }
            return true;
        }
    }
}