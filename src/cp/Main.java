package cp;

import cptests.*;
/**
 * La classe executable pour les tests fourni dans le sujets du tp a récuperer dans la bibliotheque de test  
 * 
 * @author Moali & Talamalek
 */
public class Main {
    public static void main(String[] args) {
        boolean ok = true;

        // Partie 1 : Backtrack
        ok = ok && AbstractSolverTests.testIsConsistent();
        ok = ok && BacktrackSolverTests.testSolve();

        // Partie 2 : Arc Consistency + MAC
        ok = ok && ArcConsistencyTests.testEnforceNodeConsistency();
        ok = ok && ArcConsistencyTests.testRevise();
        ok = ok && ArcConsistencyTests.testAC1();
        ok = ok && MACSolverTests.testSolve();

        // Partie 3 : Heuristiques
        ok = ok && NbConstraintsVariableHeuristicTests.testBest();
        ok = ok && DomainSizeVariableHeuristicTests.testBest();
        ok = ok && RandomValueHeuristicTests.testOrdering();
        ok = ok && HeuristicMACSolverTests.testSolve();

        System.out.println(ok ? " All tests OK" : " At least one test KO");
    }
}