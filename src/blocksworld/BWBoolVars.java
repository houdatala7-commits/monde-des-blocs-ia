package blocksworld;

import java.util.*;
import modelling.BooleanVariable;

/**
 * Variables booléennes du monde des blocs, pour l'extraction de connaissances.
 *
 * Quatre familles de variables :
 *  - on_{b,c} : le bloc b est directement sur le bloc c,
 *  - ontable_{b,p} : le bloc b est sur la table, dans la pile p,
 *  - fixed_b : un bloc est posé sur b,
 *  - free_p : la pile p est vide.
 *
 * @author Moali & Talamalek
 */
public class BWBoolVars {

    /** Nombre de blocs. */
    private final int n;

    /** Nombre de piles. */
    private final int m;

    /** on[b][c] : b est directement sur c (null si b == c). */
    private final BooleanVariable[][] on;

    /** onTable[b][p] : b est sur la table, dans la pile p. */
    private final BooleanVariable[][] onTable;

    /** fixed[b] : un bloc est posé sur b. */
    private final BooleanVariable[] fixed;

    /** free[p] : la pile p est vide. */
    private final BooleanVariable[] free;

    /**
     * Construit toutes les variables booléennes.
     *
     * @param n le nombre de blocs
     * @param m le nombre de piles
     */
    public BWBoolVars(int n, int m) {
        this.n = n;
        this.m = m;
        on = new BooleanVariable[n][n];
        onTable = new BooleanVariable[n][m];
        fixed = new BooleanVariable[n];
        free = new BooleanVariable[m];

        for (int b = 0; b < n; b++) {
            for (int c = 0; c < n; c++) {
                if (b != c) on[b][c] = new BooleanVariable("on" + b + "," + c);
            }
            for (int p = 0; p < m; p++) {
                onTable[b][p] = new BooleanVariable("ontable" + b + "," + p);
            }
            fixed[b] = new BooleanVariable("fixed" + b);
        }
        for (int p = 0; p < m; p++) {
            free[p] = new BooleanVariable("free" + p);
        }
    }

    /**
     * Retourne l'ensemble de toutes les variables booléennes.
     *
     * @return l'ensemble des variables
     */
    public Set<BooleanVariable> getVariables() {
        Set<BooleanVariable> vars = new HashSet<>();
        for (int b = 0; b < n; b++) {
            for (int c = 0; c < n; c++) {
                if (b != c) vars.add(on[b][c]);
            }
            for (int p = 0; p < m; p++) vars.add(onTable[b][p]);
            vars.add(fixed[b]);
        }
        for (int p = 0; p < m; p++) vars.add(free[p]);
        return vars;
    }

    /**
     * Retourne les variables vraies pour un état : c'est une transaction de
     * la base de données (les variables fausses n'y figurent pas).
     *
     * @param state l'état, sous forme de liste de piles (du bas vers le haut)
     * @return l'ensemble des variables qui valent true
     */
    public Set<BooleanVariable> getItems(List<List<Integer>> state) {
        Set<BooleanVariable> items = new HashSet<>();
        for (int p = 0; p < m; p++) {
            if (p >= state.size() || state.get(p).isEmpty()) {
                items.add(free[p]);              // pile vide
                continue;
            }
            List<Integer> pile = state.get(p);
            items.add(onTable[pile.get(0)][p]);  // bloc du bas
            for (int i = 1; i < pile.size(); i++) {
                int b = pile.get(i);
                int dessous = pile.get(i - 1);
                items.add(on[b][dessous]);       // b sur dessous
                items.add(fixed[dessous]);       // dessous est bloqué
            }
        }
        return items;
    }
}