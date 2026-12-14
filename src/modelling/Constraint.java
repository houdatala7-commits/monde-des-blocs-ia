package modelling;

import java.util.Set;
import java.util.Map;


/**
 * Interface représentant une contrainte.
 * 
 * Une contrainte porte sur un ensemble de variables (son scope)
 * et peut être vérifiée sur une instanciation donnée.
 * 
 *@author Moali & Talamalek
 */
public interface Constraint{

    /**
     * Retourne l'ensemble des variables concernées par la contrainte.
     * 
     * @return le scope (ensemble de variables)
     */
    Set<Variable> getScope();

    
    /**
     * Vérifie si une instanciation satisfait la contrainte.
     * 
     * @param instanciation l'instanciation à vérifier
     * @return true si la contrainte est satisfaite, false sinon
     * @throws IllegalArgumentException si l'instanciation est incomplète
     */    
    boolean isSatisfiedBy(Map<Variable, Object> instanciation);
}










