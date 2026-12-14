package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;

/**
 * Génère toutes les actions de déplacement d'un monde des blocs.
 *
 * Quatre types d'actions, chacune de coût 1 :
 *  1. un bloc passe du dessus d'un bloc au dessus d'un autre bloc,
 *  2. un bloc passe du dessus d'un bloc à une pile vide,
 *  3. un bloc passe du bas d'une pile au dessus d'un bloc,
 *  4. un bloc passe du bas d'une pile à une autre pile vide.
 *
 * @author Moali & Talamalek
 */
public class BWActs {

    /** Les variables du monde des blocs. */
    private final BWVars v;

    /**
     * Construit le générateur d'actions.
     *
     * @param v les variables du monde des blocs
     */
    public BWActs(BWVars v) { this.v = v; }

    /**
     * Retourne l'ensemble de toutes les actions possibles, pour toutes les
     * combinaisons de blocs et de piles. Chaque action a trois préconditions
     * et trois effets atomiques.
     *
     * @return l'ensemble des actions
     */
    public Set<Action> getActions() {
        Set<Action> actions = new HashSet<>();
        int n = v.getNbBlocks();
        int m = v.getNbStacks();

        // Type 1 : b de sur b1 vers sur b2
        for (int b = 0; b < n; b++) {
            for (int b1 = 0; b1 < n; b1++) {
                for (int b2 = 0; b2 < n; b2++) {
                    if (b == b1 || b == b2 || b1 == b2) continue;
                    Map<Variable, Object> pre = new HashMap<>();
                    pre.put(v.on(b), b1);
                    pre.put(v.fixed(b), false);
                    pre.put(v.fixed(b2), false);

                    Map<Variable, Object> eff = new HashMap<>();
                    eff.put(v.on(b), b2);
                    eff.put(v.fixed(b1), false);
                    eff.put(v.fixed(b2), true);

                    actions.add(new BasicAction(pre, eff, 1));
                }
            }
        }

        // Type 2 : b de sur b1 vers une pile vide p
        for (int b = 0; b < n; b++) {
            for (int b1 = 0; b1 < n; b1++) {
                if (b == b1) continue;
                for (int p = 0; p < m; p++) {
                    Map<Variable, Object> pre = new HashMap<>();
                    pre.put(v.on(b), b1);
                    pre.put(v.fixed(b), false);
                    pre.put(v.free(p), true);

                    Map<Variable, Object> eff = new HashMap<>();
                    eff.put(v.on(b), BWVars.stack(p));
                    eff.put(v.fixed(b1), false);
                    eff.put(v.free(p), false);

                    actions.add(new BasicAction(pre, eff, 1));
                }
            }
        }

        // Type 3 : b du bas d'une pile p vers sur b1
        for (int b = 0; b < n; b++) {
            for (int b1 = 0; b1 < n; b1++) {
                if (b == b1) continue;
                for (int p = 0; p < m; p++) {
                    Map<Variable, Object> pre = new HashMap<>();
                    pre.put(v.on(b), BWVars.stack(p));
                    pre.put(v.fixed(b), false);
                    pre.put(v.fixed(b1), false);

                    Map<Variable, Object> eff = new HashMap<>();
                    eff.put(v.on(b), b1);
                    eff.put(v.free(p), true);
                    eff.put(v.fixed(b1), true);

                    actions.add(new BasicAction(pre, eff, 1));
                }
            }
        }

        // Type 4 : b du bas d'une pile p vers une pile vide p1
        for (int b = 0; b < n; b++) {
            for (int p = 0; p < m; p++) {
                for (int p1 = 0; p1 < m; p1++) {
                    if (p == p1) continue;
                    Map<Variable, Object> pre = new HashMap<>();
                    pre.put(v.on(b), BWVars.stack(p));
                    pre.put(v.fixed(b), false);
                    pre.put(v.free(p1), true);

                    Map<Variable, Object> eff = new HashMap<>();
                    eff.put(v.on(b), BWVars.stack(p1));
                    eff.put(v.free(p), true);
                    eff.put(v.free(p1), false);

                    actions.add(new BasicAction(pre, eff, 1));
                }
            }
        }

        return actions;
    }
}