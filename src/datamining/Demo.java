package datamining;

import java.util.HashSet;
import java.util.Set;
import modelling.BooleanVariable;

/**
 * Classe de démonstration pour le package datamining.
 *
 * Crée une base de données transactionnelle simple basée sur l'exemple
 * de la diapositive 4 du PDF (diaposExempleBlocs_25-26.pdf).
 * Exécute l'algorithme Apriori pour trouver les itemsets fréquents,
 * puis exécute le BruteForceAssociationRuleMiner pour extraire les
 * règles d'association valides et affiche les résultats sur la console.
 * 
 * @author Moali & Talamalek
 */
public class Demo {

    /**
     * Point d'entrée principal pour la démonstration.
     *
     * @param args Les arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {

        System.out.println("/*----------------DataMining Demo ----------------*/");

        //Création des items
        BooleanVariable chaussures = new BooleanVariable("chaussures");
        BooleanVariable chemise = new BooleanVariable("chemise");
        BooleanVariable veste = new BooleanVariable("veste");
        BooleanVariable jeans = new BooleanVariable("jeans");
        BooleanVariable sweat = new BooleanVariable("sweat-shirt");

        Set<BooleanVariable> items = new HashSet<>();
        items.add(chaussures);
        items.add(chemise);
        items.add(veste);
        items.add(jeans);
        items.add(sweat);

        //Création de la base de données
        BooleanDatabase database = new BooleanDatabase(items);

        
        Set<BooleanVariable> trans1 = new HashSet<>();
        trans1.add(chaussures);
        trans1.add(chemise);
        trans1.add(veste);
        database.add(trans1);

        Set<BooleanVariable> trans2 = new HashSet<>();
        trans2.add(chaussures);
        trans2.add(veste);
        database.add(trans2);

        Set<BooleanVariable> trans3 = new HashSet<>();
        trans3.add(chaussures);
        trans3.add(jeans);
        database.add(trans3);

        Set<BooleanVariable> trans4 = new HashSet<>();
        trans4.add(chemise);
        trans4.add(sweat);
        database.add(trans4);

        System.out.println("\n/*----------------Apriori (Itemsets)----------------*/");
        
        float minFrequency = 0.5f;
        ItemsetMiner apriori = new Apriori(database);
        Set<Itemset> frequentItemsets = apriori.extract(minFrequency);

        System.out.println("Itemsets fréquents (freq >= " + minFrequency + ") :");
        for (Itemset itemset : frequentItemsets) {
            System.out.println(itemset);
        }

        System.out.println("\n/*----------------BruteForce (Règles)----------------*/");

        float minConfidence = 0.66f;
        AssociationRuleMiner ruleMiner = new BruteForceAssociationRuleMiner(database);
        Set<AssociationRule> rules = ruleMiner.extract(minFrequency, minConfidence);

        System.out.println("Règles (freq >= " + minFrequency + ", conf >= " + minConfidence + ") :");
        for (AssociationRule rule : rules) {
            System.out.println(rule);
        }
    }
}