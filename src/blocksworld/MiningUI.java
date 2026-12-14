package blocksworld;

import java.util.*;
import javax.swing.JComponent;
import bwmodel.BWState;
import datamining.*;
import modelling.BooleanVariable;

/**
 * Interface de la démo de fouille de données : extrait les motifs fréquents
 * et les règles d'association d'une base d'états aléatoires, puis montre les
 * règles une par une avec un état de la base qui les vérifie.
 *
 * @author Moali & Talamalek
 */
public class MiningUI implements UI {

    /** Nombre de blocs. */
    private static final int NB_BLOCS = BWHome.N;

    /** Nombre de piles. */
    private static final int NB_PILES = BWHome.M;

    /** Nombre d'états de la base de données. */
    private static final int NB_ETATS = 2000;

    /** La fenêtre principale. */
    private BWHome home;

    /** Générateur de nombres aléatoires. */
    private Random hasard = new Random();

    /**
     * Construit l'interface de fouille de données.
     *
     * @param home la fenêtre principale
     */
    public MiningUI(BWHome home) {
        this.home = home;
    }

    /**
     * Cette démo n'a pas de liste déroulante.
     *
     * @return toujours null
     */
    @Override
    public JComponent extra() {
        return null;
    }

    /**
     * Le bouton « Extraire » est toujours utilisable.
     *
     * @return toujours true
     */
    @Override
    public boolean canRun() {
        return true;
    }

    /**
     * Prépare l'écran de fouille : titres, texte du bouton et message.
     */
    @Override
    public void open() {
        home.titleL.setText("État de la base vérifiant la règle");
        home.titleR.setText("État aléatoire de la base");
        home.bRun.setText("Extraire motifs et règles");
        home.log("« Générer » tire un état ; « Extraire » lance Apriori et les règles.");
    }

    /**
     * Tire un état aléatoire, l'affiche à droite et liste ses items vrais.
     */
    @Override
    public void generate() {
        List<List<Integer>> piles = bwgeneratordemo.Demo.getState(hasard);
        home.compR.setState(home.conv.makeBWState(home.vars.getState(piles)));

        BWBoolVars variablesBool = new BWBoolVars(NB_BLOCS, NB_PILES);
        home.log("État : " + piles);
        home.log("Items vrais : " + nomsTries(variablesBool.getItems(piles)));
    }

    /**
     * Construit la base, extrait motifs et règles, puis prépare l'affichage
     * des règles (un texte et une image par règle).
     */
    @Override
    public void compute() {
        home.log("Extraction sur " + NB_ETATS + " états (fréquence ≥ 2/3, confiance ≥ 0.95)...");

        // base de données d'états aléatoires
        BWBoolVars variablesBool = new BWBoolVars(NB_BLOCS, NB_PILES);
        BooleanDatabase base = new BooleanDatabase(variablesBool.getVariables());
        Random generateurBase = new Random(42);
        List<List<List<Integer>>> etats = new ArrayList<>();
        for (int numeroEtat = 0; numeroEtat < NB_ETATS; numeroEtat++) {
            List<List<Integer>> etat = bwgeneratordemo.Demo.getState(generateurBase);
            etats.add(etat);
            base.add(variablesBool.getItems(etat));
        }

        // motifs et règles
        Set<Itemset> motifs = new Apriori(base).extract(2f / 3);
        List<AssociationRule> regles = new ArrayList<>(new BruteForceAssociationRuleMiner(base).extract(2f / 3, 0.95f));
        regles.sort((regle1, regle2) -> Float.compare(regle2.getConfidence(), regle1.getConfidence()));

        // un texte et une image par règle
        List<String> textes = new ArrayList<>();
        List<BWState<Integer>> images = new ArrayList<>();
        textes.add(motifs.size() + " motifs fréquents, " + regles.size() + " règles :");
        images.add(null);
        for (AssociationRule regle : regles) {
            textes.add(nomsTries(regle.getPremise()) + " -> " + nomsTries(regle.getConclusion())
                    + String.format("  (freq %.3f, conf %.3f)", regle.getFrequency(), regle.getConfidence()));
            images.add(chercherImage(base, etats, regle));
        }

        home.texts = textes;
        home.ruleFrames = images;
        home.idx = 0;
        home.log("Extraction terminée. « Étape suivante » : une règle à la fois.");
        home.refresh();
    }

    /**
     * Cherche le premier état de la base qui contient tous les items de la règle.
     *
     * @param base la base de données
     * @param etats les états qui ont servi à construire la base
     * @param regle la règle d'association
     * @return l'image de cet état, ou null si aucun état ne convient
     */
    private BWState<Integer> chercherImage(BooleanDatabase base,
            List<List<List<Integer>>> etats, AssociationRule regle) {
        Set<BooleanVariable> items = new HashSet<>(regle.getPremise());
        items.addAll(regle.getConclusion());
        for (int numeroEtat = 0; numeroEtat < etats.size(); numeroEtat++) {
            if (base.getTransactions().get(numeroEtat).containsAll(items)) {
                return home.conv.makeBWState(home.vars.getState(etats.get(numeroEtat)));
            }
        }
        return null;
    }

    /**
     * Retourne les noms d'un ensemble de variables, triés par ordre alphabétique.
     *
     * @param variables l'ensemble de variables
     * @return la liste triée des noms, sous forme de texte
     */
    private String nomsTries(Set<BooleanVariable> variables) {
        List<String> noms = new ArrayList<>();
        for (BooleanVariable variable : variables) {
            noms.add(variable.getName());
        }
        Collections.sort(noms);
        return noms.toString();
    }
}