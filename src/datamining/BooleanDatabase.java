package datamining;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import modelling.BooleanVariable;

/**
 * Représente une base de données transactionnelle booléenne.
 * Elle est constituée d'un ensemble d'items (variables booléennes)
 * et d'une liste de transactions, où chaque transaction est un ensemble
 * d'items présents.
 * 
 * @author Moali & Talamalek
 */

public class BooleanDatabase {
    /**
     * L'ensemble de tous les items uniques possibles dans la base de données.
     */
    private Set<BooleanVariable> items; 

    /**
     * La liste des transactions. Chaque transaction est un ensemble d'items
     * (variables booléennes).
     */
    private List<Set<BooleanVariable>> transactions;

    /**
     * Construit une nouvelle base de données booléenne.
     *
     * @param items L'ensemble de tous les items (variables booléennes)
     * qui définissent le périmètre de cette base de données.
     */
    public BooleanDatabase(Set<BooleanVariable> items) {
        this.items = items ;   
        this.transactions = new ArrayList<>();
    }

    /**
     * Ajoute une nouvelle transaction à la base de données.
     *
     * @param transaction Un ensemble d'items à ajouter.
     */
    public void add(Set<BooleanVariable> transaction) {
        this.transactions.add(transaction);
    }


    /**
     * Obtient l'ensemble de tous les items uniques possibles dans cette
     * base de données.
     *
     * @return Un ensemble (Set) de BooleanVariable.
     */
    public Set<BooleanVariable> getItems() {
        return this.items;
    }


    /**
     * Obtient la liste de toutes les transactions enregistrées dans la base
     * de données.
     *
     * @return Une liste (List) où chaque élément est un ensemble (Set)
     * d'items (BooleanVariable).
     */
    public List<Set<BooleanVariable>> getTransactions() {
        return this.transactions;
    }


    /**
     * Retourne une représentation textuelle de la base de données.
     * 
     * @return une chaîne représentant la base de données
     */
    @Override
    public String toString() {
        return "BooleanDatabase{items=" + items + ", transactions=" + transactions + "}";
    }

}
