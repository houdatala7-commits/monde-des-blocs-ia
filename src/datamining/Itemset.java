package datamining;

import java.util.Set;

import modelling.BooleanVariable;

/**
 * Représenter un ensemble d'items avec sa fréquence.
 * 
 * @author Moali & Talamalek
 */
public class Itemset {
    private Set<BooleanVariable> items;
    private float frequency;


    /**
     * Construit un nouvel itemset.
     *
     * @param items L'ensemble d'items (variables booléennes)
     * composant l'itemset.
     * @param frequency La fréquence (support) de cet itemset.
     */
    public Itemset(Set<BooleanVariable> items, float frequency) {
        this.items = items;
        this.frequency = frequency;
    }


    /**
     * Obtient l'ensemble d'items de cet itemset.
     *
     * @return Un ensemble (Set) de BooleanVariable représentant les items.
     */
    public Set<BooleanVariable> getItems() {
        return this.items;
    }

    /**
     * Obtient la fréquence de cet itemset.
     *
     * @return La fréquence (support) sous forme de float.
     */
    public float getFrequency() {
        return this.frequency;
    }

     /**
     * Retourne une représentation textuelle de l'itemset.
     *
     * @return une chaîne représentant l'itemset et sa fréquence.
     */
    @Override
    public String toString() {
        return "Itemset{items=" + items + ", frequency=" + frequency + "}";
    }

}
