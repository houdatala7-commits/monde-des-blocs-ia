package datamining;

import java.util.HashSet;
import java.util.Set;

import modelling.BooleanVariable;

/**
 * Implémentation partielle de l'interface AssociationRuleMiner.
 * 
 * Cette classe abstraite fournit un attribut database et son accesseur.
 * Elle sert de base commune à tous les extracteurs de règles d'association,
 * comme BruteForceAssociationRuleMiner.
 * 
 * @author Moali & Talamalek
 */
public abstract class AbstractAssociationRuleMiner implements AssociationRuleMiner {
    protected BooleanDatabase database;

    /**
     * Construit un extracteur avec la base donnée.
     * 
     * @param database la base de données à utiliser
     */
    public AbstractAssociationRuleMiner(BooleanDatabase database) {
        this.database = database;
    }

    /**
     * Retrouve la fréquence d'un ensemble d'items dans un ensemble d'itemsets.
     * 
     * Si l'ensemble d'items n'est pas dans la collection, on lève une
     * IllegalArgumentException (dans l'usage normal, cela ne devrait
     * pas arriver car l'itemset est censé être fréquent).
     * 
     * @param items     l'ensemble d'items dont on veut la fréquence
     * @param frenquent la collection d'itemsets (typiquement les fréquents)
     * @return la fréquence de items
     * @throws IllegalArgumentException si items n'est pas dans itemsets
     */
    public static float frequency(Set<BooleanVariable> items, Set<Itemset> frequent) {

        for (Itemset its : frequent) {
            if (its.getItems().equals(items)) {
                return its.getFrequency();
            }
        }
        throw new IllegalArgumentException("Itemset non trouvé : " + items);
    }

    /**
     * Calcule la confiance d'une règle (prémisse -> conclusion) en utilisant
     * les fréquences d'un ensemble d'itemsets pré-calculés.
     * La confiance est calculée par : freq(prémisse U conclusion) / freq(prémisse).
     *
     * @param premise    L'ensemble d'items formant la prémisse.
     * @param conclusion L'ensemble d'items formant la conclusion.
     * @param frequent   L'ensemble de tous les itemsets (avec leurs fréquences)
     *                   utilisé pour trouver les fréquences nécessaires.
     * @return La confiance (float) de la règle.
     */
    public static float confidence(Set<BooleanVariable> premise, Set<BooleanVariable> conclusion,
            Set<Itemset> frenquent) {
        // Calculer X ∪ Y
        Set<BooleanVariable> union = new HashSet<>(premise);
        union.addAll(conclusion);

        // F(X ∪ Y)
        float freqUnion = frequency(union, frenquent);

        // F(X)
        float freqPremise = frequency(premise, frenquent);

        // Conf(X -> Y) = F(X ∪ Y) / F(X)
        return freqUnion / freqPremise;
    }

    /**
     * Obtient la base de données associée à cet extracteur.
     *
     * @return La BooleanDatabase.
     */
    @Override
    public BooleanDatabase getDatabase() {
        return this.database;
    }

}
