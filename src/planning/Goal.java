package planning;

import java.util.Map;
import modelling.Variable;

/**
 * Interface représentant un but de planification.
 * 
 * Un but est une condition à satisfaire par un état.
 * 
 * @author MOALI & TALAMALEK
 */
public interface Goal {

    /**
     * Vérifie si un état satisfait le but.
     * 
     * @param state l'état à vérifier
     * @return true si le but est satisfait, false sinon
     */
    boolean isSatisfiedBy(Map<Variable, Object> state);
}