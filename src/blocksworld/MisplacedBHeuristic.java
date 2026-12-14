package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;

/**
 * Heuristique H1 : nombre de blocs mal placés.
 *
 * Un bloc est mal placé si le but impose une valeur à on_b et que l'état
 * courant en a une autre. Chaque action déplace un seul bloc, et un bloc
 * mal placé doit être déplacé au moins une fois : l'heuristique ne
 * surestime jamais le coût réel (elle est admissible).
 *
 * @author Moali & Talamalek
 */
public class MisplacedBHeuristic implements Heuristic {

    /** Les variables du monde des blocs. */
    private final BWVars v;

    /** Instanciation partielle du but. */
    private final Map<Variable, Object> goal;

    /**
     * Construit l'heuristique.
     *
     * @param v les variables du monde des blocs
     * @param goal l'instanciation partielle du but
     */
    public MisplacedBHeuristic(BWVars v, Map<Variable, Object> goal) {
        this.v = v;
        this.goal = goal;
    }

    /**
     * Estime le coût restant : le nombre de blocs dont on_b diffère du but.
     * Les blocs que le but ne mentionne pas sont ignorés.
     *
     * @param state l'état courant
     * @return l'estimation du coût restant
     */
    @Override
    public float estimate(Map<Variable, Object> state) {
        int count = 0;
        for (int b = 0; b < v.getNbBlocks(); b++) {
            Variable on = v.on(b);
            if (goal.containsKey(on) && !goal.get(on).equals(state.get(on))) {
                count++;
            }
        }
        return count;
    }
}