package datamining;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import modelling.BooleanVariable;

/**
 * Implémente l'algorithme Apriori pour l'extraction d'itemsets fréquents.
 * Hérite de AbstractItemsetMiner.
 * 
 * @author Moali & Talamalek
 */
public class Apriori extends AbstractItemsetMiner {

    /**
     * Construit une instance Apriori.
     *
     * @param database La base de données booléenne à utiliser.
     */
    public Apriori(BooleanDatabase database) {
        super(database);
    }

    /**
     * Trouve les itemsets d'un seul élément (singletons) qui sont fréquents.
     * (niveau 1).
     * @param minFrequency La fréquence minimale requise (entre 0.0 et 1.0).
     * @return Un ensemble d'Itemset contenant les singletons fréquents.
     */
    public Set<Itemset> frequentSingletons(float minFrequency) {
        Set<Itemset> res = new HashSet<>();
        for (BooleanVariable item : super.getDatabase().getItems()) {
            // Créer un singleton trié (TreeSet) pour garantir l'ordre
            Set<BooleanVariable> singleton = new TreeSet<>(COMPARATOR);
            singleton.add(item);
            // Calculer sa fréquence
            float frequency = frequency(singleton);
            // Garder seulement si la fréquence est suffisante
            if (frequency >= minFrequency) {
                res.add(new Itemset(singleton, frequency));
            }
        }
        return res;
    }

    /**
     * Combine deux itemsets triés (de taille k-1) en un nouvel itemset (de taille k).
     * Les deux ensembles doivent avoir la même taille et partager tous leurs
     * éléments sauf le dernier
     * 
     * @param item1 Le premier itemset trié (taille k).
     * @param item2 Le second itemset trié (taille k).
     * @return Le nouvel itemset de taille k+1, ou null si les
     * conditions ne sont pas remplies.
     */
    
    public static SortedSet<BooleanVariable> combine(SortedSet<BooleanVariable> set1, SortedSet<BooleanVariable> set2) {
        // Condition 1 : même taille et non vides
        if (set1.isEmpty() || set1.size() != set2.size())
            return null;

        int k = set1.size();
        Iterator<BooleanVariable> it1 = set1.iterator();
        Iterator<BooleanVariable> it2 = set2.iterator();

        // Condition 2 : les k-1 premiers items doivent être identiques
        for (int i = 0; i < k - 1; i++) {
            if (!(it1.next().equals(it2.next())))
                return null;
        }

        // Récupérer les k-èmes items
        BooleanVariable last1 = it1.next();
        BooleanVariable last2 = it2.next();

        // Condition 3 : les k-èmes items doivent être différents
        if (last1.equals(last2))
            return null;


        // Construire le résultat trié : item1 + last2
        SortedSet<BooleanVariable> res = new TreeSet<>(COMPARATOR);
        //ajoute tous les éléments de set1 dans res
        res.addAll(set1); 
        res.add(last2);

        return res;

    }


    /**
     * Vérifie que tous les sous-ensembles de taille k-1 d'un itemset
     * de taille k sont fréquents.
     * 
     * 
     * @param items Les items du candidat (taille k).
     * @param frequents La collection des itemsets fréquents de taille k-1.
     * @return true si tous les sous-ensembles sont fréquents,
     * false sinon.
     * 
     */
    public static boolean allSubsetsFrequent(Set<BooleanVariable> items, Collection<SortedSet<BooleanVariable>> frequents) {
        // Pour chaque item à retirer
        for (BooleanVariable item : items) {
            // Créer un sous-ensemble de taille k-1
            Set<BooleanVariable> sub = new TreeSet<>(COMPARATOR);
            sub.addAll(items);
            sub.remove(item);
            // Si ce sous-ensemble n'est pas dans les fréquents -> élaguer
            if (!frequents.contains(sub))
                return false;
        }
        return true;

    }


    /**
     * Extrait tous les itemsets fréquents de la base de données en utilisant
     * l'algorithme Apriori.
     *
     * @param minFrequency La fréquence (support) minimale requise.
     * @return L'ensemble de tous les itemsets fréquents (non vides).
     * 
     */
    @Override
    public Set<Itemset> extract(float minFrequency) {
        Set<Itemset> res = new HashSet<>();

        // niveau 0 et k
        Set<Itemset> singletons = frequentSingletons(minFrequency);
        res.addAll(singletons);

        // Convertir les singletons en SortedSet pour les combiner
        List<SortedSet<BooleanVariable>> nk = new ArrayList<>();
        for (Itemset s : singletons) {
            SortedSet<BooleanVariable> ts = new TreeSet<>(AbstractItemsetMiner.COMPARATOR);
            ts.addAll(s.getItems());
            nk.add(ts);
        }

        // niveau k +1
        while (!nk.isEmpty()) {
            List<SortedSet<BooleanVariable>> nkPlusUn = new ArrayList<>();
            // Générer les candidats par paires
            for (int i = 0; i < nk.size(); i++) {
                for (int j = i + 1; j < nk.size(); j++) {
                    // on combine les deux itemsets
                    SortedSet<BooleanVariable> candidat = combine(nk.get(i), nk.get(j));
                    if (candidat == null)
                        continue;
                    
                    // Élaguer si un sous-ensemble n'est pas fréquent
                    if (!allSubsetsFrequent(candidat, nk))
                        continue;

                    // Calculer la fréquence et garder si fréquent
                    float f = frequency(candidat);
                    if (f >= minFrequency) {
                        nkPlusUn.add(candidat);
                        res.add(new Itemset(candidat, f));
                    }

                }
            }
            // Passer au niveau suivant
            nk = nkPlusUn ; 
        }

        return res;

    }

}
