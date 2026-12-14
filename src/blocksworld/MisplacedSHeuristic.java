package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;

/**
 * Heuristique H2 : blocs mal placés, plus les blocs posés (directement ou
 * indirectement) sur un bloc à déplacer.
 *
 * On ne peut déplacer qu'un bloc sans rien dessus : si un bloc doit bouger,
 * tous les blocs au-dessus de lui doivent bouger avant. Chaque bloc n'est
 * compté qu'une fois, donc H1 <= H2 <= coût réel (admissible).
 *
 * @author Moali & Talamalek
 */
public class MisplacedSHeuristic implements Heuristic {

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
    public MisplacedSHeuristic(BWVars v, Map<Variable, Object> goal) {
        this.v = v;
        this.goal = goal;
    }

    /**
     * Estime le coût restant : le nombre de blocs à déplacer. On marque d'abord
     * les blocs mal placés, puis on propage vers le haut des piles jusqu'à
     * ce que plus rien ne change.
     *
     * @param state l'état courant (totalement spécifié)
     * @return l'estimation du coût restant
     */
    @Override
    public float estimate(Map<Variable, Object> state) {
        int n = v.getNbBlocks();
        boolean[] toMove = new boolean[n];

        // 1. les blocs mal placés
        for (int b = 0; b < n; b++) {
            Variable on = v.on(b);
            if (goal.containsKey(on) && !goal.get(on).equals(state.get(on))) {
                toMove[b] = true;
            }
        }

        // 2. propagation : si le bloc dessous est à déplacer, celui du dessus aussi
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int b = 0; b < n; b++) {
                if (toMove[b]) continue;
                int under = (Integer) state.get(v.on(b));
                if (under >= 0 && toMove[under]) {
                    toMove[b] = true;
                    changed = true;
                }
            }
        }

        int count = 0;
        for (int b = 0; b < n; b++) if (toMove[b]) count++;
        return count;
    }
}