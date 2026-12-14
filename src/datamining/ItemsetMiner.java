package datamining;

import java.util.Set;

/**
 * Interface pour un extracteur d'itemsets (Itemset Miner).
 * Définit les méthodes de base que doit implémenter un extracteur,
 * notamment l'accès à la base de données et la méthode d'extraction.
 * 
 * @author Moali & Talamalek
 */
public interface ItemsetMiner {

    /**
     * Obtient la base de données booléenne utilisée par cet extracteur.
     *
     * @return La BooleanDatabase associée.
     */
    public BooleanDatabase getDatabase();

    /**
     * Extrait un ensemble d'itemsets de la base de données qui satisfont
     * un seuil de fréquence (support) minimal.
     *
     * @param minFrequency La fréquence (support) minimale requise.
     * @return Un ensemble (Set) d'Itemset (qui incluent leur fréquence).
     */ 
    public Set <Itemset> extract (float minFrequency); 
}
