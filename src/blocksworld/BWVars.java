package blocksworld;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import modelling.BooleanVariable;
import modelling.Variable;

/**
 * Variables d'un monde des blocs à n blocs et m piles.
 *
 * Trois familles de variables :
 *  - on_b : sur quoi est posé le bloc b (un bloc >= 0, ou une pile < 0),
 *  - fixed_b : true si un bloc est posé sur b (b est indéplaçable),
 *  - free_p : true si la pile p est vide.
 *
 * Il y a donc 2n + m variables.
 *
 * @author Moali & Talamalek
 */
public class BWVars {

    /** Nombre de blocs. */
    private final int n;

    /** Nombre de piles. */
    private final int m;

    /** Variables on_b, une par bloc (la case b contient on_b). */
    private final Variable[] on;

    /** Variables fixed_b, une par bloc. */
    private final BooleanVariable[] fixed;

    /** Variables free_p, une par pile. */
    private final BooleanVariable[] free;

    /**
     * Construit les variables d'un monde des blocs.
     * Le domaine de on_b est {-m, ..., -1, 0, ..., n-1} privé de b.
     *
     * @param n le nombre de blocs
     * @param m le nombre de piles
     */
    public BWVars(int n, int m) {
        this.n = n;
        this.m = m;
        on = new Variable[n];
        fixed = new BooleanVariable[n];
        free = new BooleanVariable[m];
        for (int b = 0; b < n; b++) {
            Set<Object> domain = new HashSet<>();
            for (int val = -m; val < n; val++) {
                if (val != b)
                    domain.add(val);
            }
            on[b] = new Variable("on" + b, domain);
            fixed[b] = new BooleanVariable("fixed" + b);

        }
        for (int p = 0; p < m; p++) {
            free[p] = new BooleanVariable("free" + p);
        }

    }

    /**
     * Retourne le nombre de blocs.
     *
     * @return le nombre de blocs n
     */
    public int getNbBlocks() {
        return n;
    }

    /**
     * Retourne le nombre de piles.
     *
     * @return le nombre de piles m
     */
    public int getNbStacks() {
        return m;
    }

    /**
     * Retourne la variable on_b.
     *
     * @param b le numéro du bloc
     * @return la variable on_b
     */
    public Variable on(int b) {
        return on[b];
    }

    /**
     * Retourne la variable fixed_b.
     *
     * @param b le numéro du bloc
     * @return la variable fixed_b
     */
    public BooleanVariable fixed(int b) {
        return fixed[b];
    }

    /**
     * Retourne la variable free_p.
     *
     * @param p le numéro de la pile
     * @return la variable free_p
     */
    public BooleanVariable free(int p) {
        return free[p];
    }

    /**
     * Retourne la valeur qui code la pile p dans le domaine de on_b.
     * La pile 0 est codée -1, la pile 1 est codée -2, etc. (le +1 évite
     * de confondre la pile 0 avec le bloc 0).
     *
     * @param p le numéro de la pile
     * @return la valeur négative qui code la pile
     */
    public static int stack(int p) {
        return -(p + 1);
    }

    /**
     * Retourne l'ensemble de toutes les variables (on, fixed et free).
     *
     * @return l'ensemble des 2n + m variables
     */
    public Set<Variable> getVariables() {
        Set<Variable> vars = new HashSet<>();
        vars.addAll(Arrays.asList(on));
        vars.addAll(Arrays.asList(fixed));
        vars.addAll(Arrays.asList(free));
        return vars;
    }

    /**
     * Construit l'instanciation complète correspondant à une liste de piles.
     * Chaque pile est donnée du bas vers le haut. fixed_b vaut true si un bloc
     * est posé sur b, et free_p vaut true si la pile p est vide.
     *
     * @param stacks la liste des piles (chaque pile est une liste de blocs)
     * @return l'instanciation de toutes les variables
     */
    public Map<Variable, Object> getState(List<List<Integer>> stacks) {
        Map<Variable, Object> s = new HashMap<>();

        //valeurs par défaut
        for (int b = 0; b < n; b++) {
            s.put(fixed[b], false);
        }
        for (int p = 0; p < m; p++) {
            s.put(free[p], true);
        }

        //on parcourt les piles données
        for (int p = 0; p < stacks.size(); p++) {
            List<Integer> pile = stacks.get(p);

            if (!pile.isEmpty()) {
                s.put(free[p], false); // pile non vide
                s.put(on[pile.get(0)], stack(p)); // bloc du bas : sur la table
            }

            for (int i = 1; i < pile.size(); i++) {
                int bloc = pile.get(i);
                int dessous = pile.get(i - 1);
                s.put(on[bloc], dessous); // bloc posé sur le dessous
                s.put(fixed[dessous], true); // le dessous est bloqué
            }
        }
        return s;
    }
}