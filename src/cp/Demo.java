package cp;

import java.util.*;
import modelling.*;

/**
 * Démonstration des solveurs de problèmes de satisfaction de contraintes (CSP).
 * 
 * Cette démo illustre deux cas :
 *   1. Coloration de graphe : 4 variables, 4 contraintes de différence.
 *      Une solution existe (suffisamment de couleurs pour les variables).
 *   2. Cas sans solution : 4 variables toutes différentes avec seulement
 *      3 couleurs. Aucune solution ne peut exister (principe des tiroirs).
 * 
 * Pour chaque problème, les solveurs suivants sont testés :
 *   - BacktrackSolver : recherche en profondeur avec retour arrière,
 *   - MACSolver : Backtrack + Arc Consistency,
 *   - HeuristicMACSolver avec DomainSizeVariableHeuristic (domaine minimum),
 *   - HeuristicMACSolver avec NbConstraintsVariableHeuristic (nombre de contraintes).
 * 
 * 
 * @author Moali & Talamalek
 */
public class Demo {

    /**
     * Point d'entrée principal de la démonstration.
     * 
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("DEMO de Satisfaction de contraintes");
        System.out.println("========================================\n");

        // ---------- Problème 1 : coloration (solution existe) ----------
        
        Set<Object> couleurs = new HashSet<>();
        couleurs.add("rouge") ; 
        couleurs.add("vert")  ;
        couleurs.add("bleu")  ;
        Variable a = new Variable("A", couleurs);
        Variable b = new Variable("B", couleurs);
        Variable c = new Variable("C", couleurs);
        Variable d = new Variable("D", couleurs);
        Set<Variable> vars1 = new HashSet<>();
        vars1.add(a) ;        
        vars1.add(b) ;
        vars1.add(c) ;
        vars1.add(d) ;


        Set<Constraint> ctr1 = new HashSet<>();
       // Contraintes : a != b, b != c, C != D, A != C
        ctr1.add(new DifferenceConstraint(a, b));
        ctr1.add(new DifferenceConstraint(b, c));
        ctr1.add(new DifferenceConstraint(c, d));
        ctr1.add(new DifferenceConstraint(a, c));

        System.out.println("--- 1. Coloration : " + vars1.size() + " variables, "+ ctr1.size() + " contraintes ---\n");
        lancerTous(vars1, ctr1);

        // ---------- Problème 2 : sans solution (4 variables, 3 couleurs, toutes différentes) ----------
        Variable e = new Variable("E", couleurs);
        Variable f = new Variable("F", couleurs);
        Variable g = new Variable("G", couleurs);
        Variable h = new Variable("H", couleurs);
        Set<Variable> vars2 = new HashSet<>();
        vars2.add(e) ;        
        vars2.add(f) ;
        vars2.add(g) ;
        vars2.add(h) ;

        List<Variable> l = new ArrayList<>();
        l.add(e) ; 
        l.add(f) ; 
        l.add(g) ;
        l.add(h) ; 

        // Contraintes : toutes les paires doivent être différentes
        // -> impossible avec seulement 3 couleurs pour 4 variables
        Set<Constraint> ctr2 = new HashSet<>();
        for (int i = 0; i < l.size(); i++) {
            for (int j = i + 1; j < l.size(); j++) {
                ctr2.add(new DifferenceConstraint(l.get(i), l.get(j)));
            }
        }

        System.out.println("\n--- 2. Sans solution : 4 variables toutes différentes, 3 couleurs ---\n");
        lancerTous(vars2, ctr2);

        
    }

    /**
     * Lance tous les solveurs sur le CSP donné et affiche leurs résultats.
     * 
     * @param vars les variables du CSP
     * @param ctr  les contraintes du CSP
     */
    private static void lancerTous(Set<Variable> vars, Set<Constraint> ctr) {
        executer("Backtrack          ", new BacktrackSolver(vars, ctr));
        executer("MAC                ", new MACSolver(vars, ctr));
        executer("MAC + dom. min     ", new HeuristicMACSolver(vars, ctr, new DomainSizeVariableHeuristic(false), new RandomValueHeuristic(new Random())));
        executer("MAC + nb contraintes", new HeuristicMACSolver(vars, ctr,new NbConstraintsVariableHeuristic(ctr, true), new RandomValueHeuristic(new Random())));
    }

    /**
     * Exécute un solveur, mesure son temps d'exécution et affiche le résultat.
     * 
     * @param nom    le nom du solveur (pour l'affichage)
     * @param solver le solveur à exécuter
     */
    private static void executer(String nom, Solver solver) {
        long t0 = System.nanoTime();
        Map<Variable, Object> solution = solver.solve();
        long t1 = System.nanoTime();
        System.out.println(nom + " " + (t1 - t0) / 1_000_000.0 + " ms   "+ (solution == null ? "aucune solution" : solution));
    }
}