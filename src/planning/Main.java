package planning;


import planningtests.BasicActionTests;
import planningtests.BasicGoalTests;
import planningtests.DFSPlannerTests;
import planningtests.BFSPlannerTests;
import planningtests.DijkstraPlannerTests;
import planningtests.AStarPlannerTests;



/**
 * Classe exécutable pour lancer les tests unitaires du package planning.
 * 
 * Chaque test est appelé via les méthodes statiques des classes de test
 * fournies dans la bibliothèque planningtests.
 * 
 * @author MOALI & TALAMALEK
 */
public class Main {
    public static void main(String[] args) {
        boolean ok = true;
        // tests sur les methodes des classes BasicAction et BasicGoal 
        ok = ok && BasicActionTests.testIsApplicable();
        ok = ok && BasicActionTests.testSuccessor();
        ok = ok && BasicActionTests.testGetCost();
        ok = ok && BasicGoalTests.testIsSatisfiedBy();

        // tests des planner largeur et profondeur 
        ok = ok && DFSPlannerTests.testPlan();
        ok = ok && BFSPlannerTests.testPlan();

        // tests de djikstra et A* 
        ok = ok && DijkstraPlannerTests.testPlan();
        ok = ok && AStarPlannerTests.testPlan();

        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }

}























