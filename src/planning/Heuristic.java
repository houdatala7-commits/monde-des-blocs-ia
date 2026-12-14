package planning;

import java.util.Map;
import modelling.Variable;

/**
 * Interface représentant une heuristique.
 * 
 * Une heuristique est une estimation du cout restant pour atteindre
 * le but depuis un état donné. Elle est utilisée par A* pour guider
 * la recherche (Admissible et Monotone).
 * 
 * @author MOALI & TALAMALEK
 */
public interface Heuristic {

    /**
     * Estime le cout d'un plan optimal depuis un état jusqu'au but.
     * 
     * @param state l'état courant
     * @return l'estimation du coût restant
     */
    float estimate(Map<Variable, Object> state);
}