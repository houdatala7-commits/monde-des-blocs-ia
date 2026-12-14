package planning;

import java.util.Map;
import modelling.Variable;

/**
 * Heuristique nulle : retourne toujours 0.
 * Utilisée pour les tests et avec A* (équivalent à Dijkstra).
 * 
 * @author MOALI & TALAMALEK
 */

public class NullHeuristic implements Heuristic {
    @Override
    public float estimate(Map<Variable, Object> state) {
        return 0; //une heuristique qui retourne 0
    }
}