package planning;

import java.util.Map;
import modelling.Variable;


/**
 * Interface représentant une action de planification.
 * 
 * Une action est définie par :
 * - ses préconditions (isApplicable)
 * - ses effets (successor)
 * - son cout (getCost)
 * 
 * @author MOALI & TALAMALEK
 */
public interface Action {

    /**
     * Vérifie si l'action est applicable dans un état donné.
     * 
     * @param state l'état courant
     * @return true si les préconditions sont satisfaites, false sinon
     */
    boolean isApplicable(Map<Variable,Object> state);

    /**
     * Applique l'action et retourne le nouvel état.
     * 
     * @param state l'état courant
     * @return le nouvel état après application des effets
     */
    Map<Variable,Object> successor(Map<Variable, Object> state);

    /**
     * Retourne le coût de l'action.
     * 
     * @return le coût (entier positif)
     */
    int getCost();
}




























