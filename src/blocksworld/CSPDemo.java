package blocksworld;

import java.util.*;
import modelling.*;
import cp.*;

/**
 * Démonstration des problèmes de satisfaction de contraintes : résout le
 * monde des blocs avec chaque solveur, pour plusieurs combinaisons de
 * contraintes.
 *
 * @author Moali & Talamalek
 */
public class CSPDemo {

    /**
     * Affiche une solution sous forme de piles (du bas vers le haut) :
     * pour chaque pile, on cherche le bloc posé sur la table, puis celui
     * posé sur lui, et ainsi de suite.
     *
     * @param v les variables du monde des blocs
     * @param sol la solution du solveur (null s'il n'y en a pas)
     */
    private static void afficherSolution(BWVars v, Map<Variable, Object> sol) {
        if (sol == null) {
            System.out.println("  solution : aucune");
            return;
        }
        int n = v.getNbBlocks(), m = v.getNbStacks();
        for (int p = 0; p < m; p++) {
            List<Integer> pile = new ArrayList<>();
            // bloc du bas : celui dont on_b = stack(p)
            int courant = -1;
            for (int b = 0; b < n; b++) {
                if (sol.get(v.on(b)).equals(BWVars.stack(p))) courant = b;
            }
            while (courant != -1) {
                pile.add(courant);
                int suivant = -1;
                for (int b = 0; b < n; b++) {
                    if (sol.get(v.on(b)).equals(courant)) suivant = b;
                }
                courant = suivant;
            }
            System.out.println("  pile " + p + " : " + pile);
        }
    }

    /**
     * Lance un solveur et affiche son temps de calcul et sa solution.
     *
     * @param nom le nom du solveur
     * @param solver le solveur à lancer
     * @param v les variables du monde des blocs
     */
    private static void lancer(String nom, Solver solver, BWVars v) {
        long t = System.currentTimeMillis();
        Map<Variable, Object> sol = solver.solve();
        long ms = System.currentTimeMillis() - t;
        System.out.println("--- " + nom + " (" + ms + " ms)");
        afficherSolution(v, sol);
    }

    /**
     * Résout un problème avec tous les solveurs : Backtrack, MAC et deux
     * HeuristicMAC (variable de plus petit domaine, variable la plus contrainte).
     *
     * @param titre le titre de la section
     * @param v les variables du monde des blocs
     * @param cs les contraintes du problème
     */
    private static void resoudre(String titre, BWVars v, Set<Constraint> cs) {
        System.out.println("===== " + titre + " =====");
        Set<Variable> vars = v.getVariables();
        Random rnd = new Random(42);

        lancer("Backtrack", new BacktrackSolver(vars, cs), v);
        lancer("MAC", new MACSolver(vars, cs), v);
        lancer("HMAC (domaine min, aleatoire)", new HeuristicMACSolver(vars, cs, new DomainSizeVariableHeuristic(false), new RandomValueHeuristic(rnd)), v);
        lancer("HMAC (plus de contraintes, aleatoire)", new HeuristicMACSolver(vars, cs, new NbConstraintsVariableHeuristic(cs, true), new RandomValueHeuristic(rnd)), v);
    }

    /**
     * Point d'entrée : résout six combinaisons de contraintes.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        int n = 6, m = 3;
        BWVars v = new BWVars(n, m);

        Set<Constraint> base = new BWConsts(v).getConstraints();
        Set<Constraint> reg = new RegularConsts(v).getConstraints();
        Set<Constraint> inc = new IncreasingConsts(v).getConstraints();
        Set<Constraint> onePile = new OnePileConsts(v).getConstraints();
        Set<Constraint> alt = new AlternatingConsts(v).getConstraints();

        // Ex 9 : régulière
        Set<Constraint> c1 = new HashSet<>(base);
        c1.addAll(reg);
        resoudre("Reguliere", v, c1);

        // Ex 10 : croissante, puis les deux
        Set<Constraint> c2 = new HashSet<>(base);
        c2.addAll(inc);
        resoudre("Croissante", v, c2);

        Set<Constraint> c3 = new HashSet<>(base);
        c3.addAll(reg);
        c3.addAll(inc);
        resoudre("Reguliere + croissante", v, c3);

        // une seule pile et régulière
        Set<Constraint> c4 = new HashSet<>(base);
        c4.addAll(onePile);
        c4.addAll(reg);
        resoudre("Une pile + reguliere", v, c4);

        // une seule pile et croissante
        Set<Constraint> c5 = new HashSet<>(base);
        c5.addAll(onePile);
        c5.addAll(inc);
        resoudre("Une pile + croissante", v, c5);

        // alternance de piles vides et non vides, et croissante
        Set<Constraint> c6 = new HashSet<>(base);
        c6.addAll(alt);
        c6.addAll(inc);
        resoudre("Alternee + croissante", v, c6);
    }
}