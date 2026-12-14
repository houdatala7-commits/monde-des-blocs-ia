package datamining;

import java.util.Comparator;
import java.util.Set;

import modelling.BooleanVariable;

/**
 * Classe de base abstraite pour les extracteurs d'itemsets (Itemset Miner).
 * Elle implémente l'interface ItemsetMiner et fournit des
 * fonctionnalités communes, notamment un comparateur statique et
 * une méthode de calcul de la fréquence.
 * 
 * @author Moali & Talamalek
 */
public abstract class AbstractItemsetMiner implements ItemsetMiner {

    /**
     * La base de données (l'ensemble des transactions) sur laquelle
     * l'extracteur opère et elle est partagé par toutes les sous-classes.
     */
    private BooleanDatabase database;

    /**
     * Un comparateur statique et immuable pour trier les BooleanVariable
     * alphabétiquement en se basant sur leur nom.
     * Ceci est utile pour assurer un ordre canonique des itemsets.
     */
    public static final  Comparator<BooleanVariable>  COMPARATOR =(var1, var2) -> var1.getName().compareTo(var2.getName());

    /**
     * Construit un extracteur d'itemsets.
     *
     * @param database La base de données booléenne contenant les transactions
     * à analyser.
     */
    public AbstractItemsetMiner(BooleanDatabase database) {
        this.database = database;
    }

    /**
     * Obtient la base de données associée à cet extracteur.
     *
     * @return La BooleanDatabase utilisée par cet extracteur.
     */
    @Override
    public BooleanDatabase getDatabase() {
        return this.database;
    }

    /**
     * Calcule la fréquence relative (support) d'un itemset donné dans la
     * base de données.
     *
     * La fréquence est le nombre de transactions contenant tous les items
     * de l'itemset, divisé par le nombre total de transactions.
     *
     * @param ensItems L'ensemble de BooleanVariable (l'itemset) dont on
     * souhaite calculer la fréquence.
     * @return La fréquence sous forme de float (entre 0.0 et 1.0).
     * Retourne 0 si la base de données est vide.
     */
    public float frequency(Set<BooleanVariable> items) {
        int cmp = 0;
        float size = this.database.getTransactions().size();
        if (size == 0) return  0 ;  
        for (Set<BooleanVariable> t : this.database.getTransactions()) {
            if (t.containsAll(items))
                cmp++;
        }
        return cmp / size;
}

}
