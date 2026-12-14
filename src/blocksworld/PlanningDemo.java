package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;

/**
 * Démonstration de la planification : lance tous les planificateurs sur le
 * même problème et affiche leur temps de calcul, leur nombre de noeuds
 * explorés et le plan trouvé.
 *
 * @author Moali & Talamalek
 */
public class PlanningDemo {

    /**
     * Affiche le résultat d'un planificateur. Un plan de plus de 20 actions
     * n'est pas affiché en entier.
     *
     * @param nom le nom du planificateur
     * @param plan le plan trouvé (null s'il n'y en a pas)
     * @param ms le temps de calcul en millisecondes
     * @param noeuds le nombre de noeuds explorés
     */
    private static void afficher(String nom, List<Action> plan, long ms, int noeuds) {
        System.out.println("=== " + nom + " ===");
        System.out.println("  temps   : " + ms + " ms");
        System.out.println("  noeuds  : " + noeuds);
        if (plan == null) {
            System.out.println("  plan    : aucun");
        } else {
            System.out.println("  longueur: " + plan.size());
            if (plan.size() <= 20) {
                System.out.println("  plan    : " + plan);
            } else {
                System.out.println("  plan    : (trop long pour l'affichage)");
            }
        }
    }

    /**
     * Point d'entrée : lance BFS, DFS, Dijkstra et A* (nulle, H1, H2).
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        int n = 5, m = 3;
        BWVars v = new BWVars(n, m);

        // etat initial : une seule pile (0,1,2,3,4), deux piles vides
        List<List<Integer>> piles = new ArrayList<>();
        piles.add(Arrays.asList(0, 1, 2, 3, 4));
        piles.add(new ArrayList<Integer>());
        piles.add(new ArrayList<Integer>());
        Map<Variable, Object> init = v.getState(piles);

        // but partiel : pile 1 = (4, 3, 2) du bas vers le haut
        Map<Variable, Object> goalMap = new HashMap<>();
        goalMap.put(v.on(4), BWVars.stack(1));
        goalMap.put(v.on(3), 4);
        goalMap.put(v.on(2), 3);
        Goal goal = new BasicGoal(goalMap);

        Set<Action> actions = new BWActs(v).getActions();
        System.out.println("Nombre d'actions : " + actions.size());

        long t;
        List<Action> plan;

        // BFS
        BFSPlanner bfs = new BFSPlanner(init, actions, goal);
        bfs.activateNodeCount(true);
        t = System.currentTimeMillis();
        plan = bfs.plan();
        afficher("BFS", plan, System.currentTimeMillis() - t, bfs.getExploredNodes());

        // DFS
        DFSPlanner dfs = new DFSPlanner(init, actions, goal);
        dfs.activateNodeCount(true);
        t = System.currentTimeMillis();
        plan = dfs.plan();
        afficher("DFS", plan, System.currentTimeMillis() - t, dfs.getExploredNodes());

        // Dijkstra
        DijkstraPlanner dij = new DijkstraPlanner(init, actions, goal);
        dij.activateNodeCount(true);
        t = System.currentTimeMillis();
        plan = dij.plan();
        afficher("Dijkstra", plan, System.currentTimeMillis() - t, dij.getExploredNodes());

        // A* heuristique nulle
        AStarPlanner a0 = new AStarPlanner(init, actions, goal, new NullHeuristic());
        a0.activateNodeCount(true);
        t = System.currentTimeMillis();
        plan = a0.plan();
        afficher("A* (nulle)", plan, System.currentTimeMillis() - t, a0.getExploredNodes());

        // A* H1
        AStarPlanner a1 = new AStarPlanner(init, actions, goal, new MisplacedBHeuristic(v, goalMap));
        a1.activateNodeCount(true);
        t = System.currentTimeMillis();
        plan = a1.plan();
        afficher("A* (H1 blocs mal places)", plan, System.currentTimeMillis() - t, a1.getExploredNodes());

        // A* H2
        AStarPlanner a2 = new AStarPlanner(init, actions, goal, new MisplacedSHeuristic(v, goalMap));
        a2.activateNodeCount(true);
        t = System.currentTimeMillis();
        plan = a2.plan();
        afficher("A* (H2 piles mal placees)", plan, System.currentTimeMillis() - t, a2.getExploredNodes());
    }
}