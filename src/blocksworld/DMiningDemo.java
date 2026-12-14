package blocksworld;

import java.util.*;
import datamining.*;
import modelling.BooleanVariable;

/**
 * Démonstration de l'extraction de connaissances : génère une base d'états
 * aléatoires, puis extrait les motifs fréquents et les règles d'association.
 *
 * @author Moali & Talamalek
 */
public class DMiningDemo {

    /**
     * Point d'entrée : 5 blocs, 5 piles, 10 000 états, fréquence minimale 2/3
     * et confiance minimale 0,95.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        int n = 5, m = 5, nbInstances = 10_000;
        float minFreq = 2f / 3, minConf = 0.95f;

        BWBoolVars bv = new BWBoolVars(n, m);
        BooleanDatabase db = new BooleanDatabase(bv.getVariables());

        Random random = new Random(42);
        for (int i = 0; i < nbInstances; i++) {
            List<List<Integer>> state = bwgeneratordemo.Demo.getState(random);
            db.add(bv.getItems(state));
        }
        System.out.println("Base : " + db.getTransactions().size() + " instances");

        // motifs fréquents
        long t = System.currentTimeMillis();
        Set<Itemset> itemsets = new Apriori(db).extract(minFreq);
        System.out.println("\n=== Motifs de frequence >= 2/3 (" + itemsets.size() + ", " + (System.currentTimeMillis() - t) + " ms) ===");
        for (Itemset is : itemsets) System.out.println(is);

        // règles d'association
        t = System.currentTimeMillis();
        Set<AssociationRule> rules = new BruteForceAssociationRuleMiner(db).extract(minFreq, minConf);
        System.out.println("\n=== Regles (freq >= 2/3, conf >= 0.95) (" + rules.size() + ", " + (System.currentTimeMillis() - t) + " ms) ===");
        for (AssociationRule r : rules) System.out.println(r);
    }
}