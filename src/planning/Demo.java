package planning;

import java.util.*;
import modelling.BooleanVariable;
import modelling.Variable;

/**
 * Démo de planification : comparaison des 4 algorithmes. Temps affiché en
 * millisecondes avec décimales.
 *
 * @author MOALI & TALAMALEK
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("DEMO de Planification");
        System.out.println("========================================\n");

        // ---------- Variables ----------
        Variable a = new BooleanVariable("a");
        Variable b = new BooleanVariable("b");
        Variable c = new BooleanVariable("c");
        Variable d = new BooleanVariable("d");

        // ---------- État initial ----------
        Map<Variable, Object> initial = new HashMap<>();
        initial.put(a, false);
        initial.put(b, false);
        initial.put(c, false);
        initial.put(d, false);

        // ---------- État but ----------
        Map<Variable, Object> goalState = new HashMap<>();
        goalState.put(a, true);
        goalState.put(b, true);
        goalState.put(c, true);
        goalState.put(d, true);

        Goal goal = new BasicGoal(goalState);

        // ---------- Actions ----------
        Set<Action> actions = new HashSet<>();

        Map<Variable, Object> eff1 = new HashMap<>();
        eff1.put(a, true);
        actions.add(new BasicAction(new HashMap<>(), eff1, 1));

        Map<Variable, Object> eff2 = new HashMap<>();
        eff2.put(b, true);
        actions.add(new BasicAction(new HashMap<>(), eff2, 1));

        Map<Variable, Object> eff3 = new HashMap<>();
        eff3.put(c, true);
        actions.add(new BasicAction(new HashMap<>(), eff3, 1));

        Map<Variable, Object> eff4 = new HashMap<>();
        eff4.put(d, true);
        actions.add(new BasicAction(new HashMap<>(), eff4, 1));

        Map<Variable, Object> eff5 = new HashMap<>();
        eff5.put(a, true);
        eff5.put(b, true);
        actions.add(new BasicAction(new HashMap<>(), eff5, 3));

        Map<Variable, Object> eff6 = new HashMap<>();
        eff6.put(c, true);
        eff6.put(d, true);
        actions.add(new BasicAction(new HashMap<>(), eff6, 3));

        Map<Variable, Object> eff7 = new HashMap<>();
        eff7.put(a, true);
        eff7.put(b, true);
        eff7.put(c, true);
        actions.add(new BasicAction(new HashMap<>(), eff7, 5));

        Map<Variable, Object> eff8 = new HashMap<>();
        eff8.put(b, true);
        eff8.put(c, true);
        eff8.put(d, true);
        actions.add(new BasicAction(new HashMap<>(), eff8, 5));

        System.out.println("Problème : 4 variables booléennes (false -> true)");
        System.out.println("Actions  : " + actions.size() + "\n");

        // ---------- Planificateurs ----------
        DFSPlanner dfs = new DFSPlanner(initial, actions, goal);
        BFSPlanner bfs = new BFSPlanner(initial, actions, goal);
        DijkstraPlanner dijkstra = new DijkstraPlanner(initial, actions, goal);

        Heuristic hNull = new NullHeuristic();

        Heuristic hAdmissible = new Heuristic() {
            @Override
            public float estimate(Map<Variable, Object> state) {
                float cost = 0f;
                for (Map.Entry<Variable, Object> e : state.entrySet()) {
                    if (Boolean.FALSE.equals(e.getValue())) {
                        cost++;
                    }
                }
                return cost;
            }
        };

        Heuristic hOver = new Heuristic() {
            @Override
            public float estimate(Map<Variable, Object> state) {
                float cost = 0f;
                for (Map.Entry<Variable, Object> e : state.entrySet()) {
                    if (Boolean.FALSE.equals(e.getValue())) {
                        cost += 3;
                    }
                }
                return cost;
            }
        };

        AStarPlanner astarNull = new AStarPlanner(initial, actions, goal, hNull);
        AStarPlanner astarAdmissible = new AStarPlanner(initial, actions, goal, hAdmissible);
        AStarPlanner astarOver = new AStarPlanner(initial, actions, goal, hOver);

        // ----------Activation des  Sondes ----------
        dfs.activateNodeCount(true);
        bfs.activateNodeCount(true);
        dijkstra.activateNodeCount(true);
        astarNull.activateNodeCount(true);
        astarAdmissible.activateNodeCount(true);
        astarOver.activateNodeCount(true);

        // ---------- Exécution ----------
        System.out.println("--- 1. Les 4 planificateurs ---\n");

        long t0, t1;

        t0 = System.nanoTime();
        List<Action> dfsPlan = dfs.plan();
        t1 = System.nanoTime();
        int dfsCost = 0;
        if (dfsPlan != null) {
            for (Action act : dfsPlan) {
                dfsCost += act.getCost();
            }
        }
        System.out.println("DFS          " + dfs.getExploredNodes() + " noeuds explorés   " + (t1 - t0) / 1_000_000.0 + " ms   cout= " + dfsCost+ "  " + dfsPlan);

        t0 = System.nanoTime();
        List<Action> bfsPlan = bfs.plan();
        t1 = System.nanoTime();
        int bfsCost = 0;
        if (bfsPlan != null) {
            for (Action act : bfsPlan) {
                bfsCost += act.getCost();
            }
        }
        System.out.println("BFS          " + bfs.getExploredNodes() + " noeuds explorés   " + (t1 - t0) / 1_000_000.0 + " ms   cout= " + bfsCost+ "  " + bfsPlan);

        t0 = System.nanoTime();
        List<Action> dijkstraPlan = dijkstra.plan();
        t1 = System.nanoTime();
        int dijkstraCost = 0;
        if (dijkstraPlan != null) {
            for (Action act : dijkstraPlan) {
                dijkstraCost += act.getCost();
            }
        }
        System.out.println("Dijkstra     " + dijkstra.getExploredNodes() + " noeuds explorés   " + (t1 - t0) / 1_000_000.0 + " ms   cout=" + dijkstraCost+ "  " + dijkstraPlan);

        t0 = System.nanoTime();
        List<Action> astarNullPlan = astarNull.plan();
        t1 = System.nanoTime();
        int astarNullCost = 0;
        if (astarNullPlan != null) {
            for (Action act : astarNullPlan) {
                astarNullCost += act.getCost();
            }
        }
        System.out.println("A* (h nulle) " + astarNull.getExploredNodes() + " noeuds explorés   " + (t1 - t0) / 1_000_000.0 + " ms  cout=" + astarNullCost + "   " + astarNullPlan);

        // ---------- A* avec 3 heuristiques ----------
        System.out.println("\n--- 2. A* avec 3 heuristiques ---\n");

        System.out.println("A* (h nulle)      " + astarNull.getExploredNodes() + " noeuds explorés   " + (t1 - t0) / 1_000_000.0 + " ms  cout=" + astarNullCost + "   " + astarNullPlan);

        t0 = System.nanoTime();
        List<Action> astarAdmPlan = astarAdmissible.plan();
        t1 = System.nanoTime();
        int astarAdmCost = 0;
        if (astarAdmPlan != null) {
            for (Action act : astarAdmPlan) {
                astarAdmCost += act.getCost();
            }
        }
        System.out.println("A* (h admissible)  " + astarAdmissible.getExploredNodes() + " noeuds explorés   " + (t1 - t0) / 1_000_000.0 + " ms  cout=" + astarAdmCost + "   " + astarAdmPlan);

        t0 = System.nanoTime();
        List<Action> astarOverPlan = astarOver.plan();
        t1 = System.nanoTime();
        int astarOverCost = 0;
        if (astarOverPlan != null) {
            for (Action act : astarOverPlan) {
                astarOverCost += act.getCost();
            }
        }
        System.out.println("A* (h sur-estimée) " + astarOver.getExploredNodes() + " noeuds explorés   " + (t1 - t0) / 1_000_000.0 + " ms  cout=" + astarOverCost + "   " + astarOverPlan);

        System.out.println("\n========================================");
        System.out.println("FIN DE LA DÉMO");
        System.out.println("========================================");
    }
}