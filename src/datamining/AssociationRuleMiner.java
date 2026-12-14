package datamining;

import java.util.Set;

/**
 * Interface pour les extracteurs de règles d'association.
 * 
 * @author Moali & Talamalek
 */
public interface AssociationRuleMiner {

    /**
     * Obtient la base de données booléenne utilisée par cet extracteur.
     * 
     * @return la base de données utilisée par l'extracteur.
     */
    public BooleanDatabase getDatabase();

    /**
     * Extrait les règles d'association dont la fréquence et la confiance
     * sont supérieures aux seuils donnés.
     * 
     * @param minFrequency la fréquence minimale
     * @param minConfidence la confiance minimale
     * @return l'ensemble des règles qui satisfont les seuils
     */
    public Set<AssociationRule> extract(float minFrequency ,float minConfidence);

}
