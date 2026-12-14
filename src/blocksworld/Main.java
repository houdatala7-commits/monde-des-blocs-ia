package blocksworld;

import java.util.*;
import modelling.Variable;
import planning.*;

/**
 * Programme principal : lance tous les planificateurs sur un même problème,
 * affiche leurs résultats, puis simule graphiquement le plan trouvé par BFS.
 *
 * @author Moali & Talamalek
 */
public class Main {

    /**
     * Affiche le résultat d'un planificateur : le plan étape par étape,
     * le temps de calcul et le nombre de noeuds explorés.
     *
     * @param titre le titre de la section
     * @param plan le plan trouvé (null s'il n'y en a pas)
     * @param debut l'instant de départ en nanosecondes
     * @param fin l'instant d'arrivée en nanosecondes
     * @param noeuds le nombre de noeuds explorés
     */
    private static void afficher(String titre, List<Action> plan, long debut, long fin, int noeuds) {
        System.out.println("---------------------* " + titre + " *---------------------");
        if (plan != null) {
            System.out.println("Voila le plan : ");
            int etape = 1;
            for (Action action : plan) {
                System.out.println("étape " + etape + " : " + action);
                etape++;
            }
        } else {
            System.out.println("Pas de plan !");
        }
        System.out.println("Temps de calcul : " + (fin - debut) / 1_000_000.0 + " ms");
        System.out.println("Noeuds explorés : " + noeuds + "\n");
    }

    /**
     * Point d'entrée : lance DFS, BFS, Dijkstra et A* (H1, H2), puis joue le
     * plan BFS dans une fenêtre.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        int nbBlocks = 5, nbPiles = 3;
        BWVars vars = new BWVars(nbBlocks, nbPiles);

        // état initial : pile 0 = (0,2), pile 1 = (1,4), pile 2 = (3)  (bas -> haut)
        List<List<Integer>> pilesInit = new ArrayList<>();
        pilesInit.add(Arrays.asList(0, 2));
        pilesInit.add(Arrays.asList(1, 4));
        pilesInit.add(Arrays.asList(3));
        Map<Variable, Object> etatInitial = vars.getState(pilesInit);

        // état but : pile 0 = (0), pile 1 = (1,2,3), pile 2 = (4)
        List<List<Integer>> pilesGoal = new ArrayList<>();
        pilesGoal.add(Arrays.asList(0));
        pilesGoal.add(Arrays.asList(1, 2, 3));
        pilesGoal.add(Arrays.asList(4));
        Map<Variable, Object> etatGoal = vars.getState(pilesGoal);

        Goal goal = new BasicGoal(etatGoal);

        // toutes les actions possibles
        Set<Action> actions = new BWActs(vars).getActions();
        System.out.println("Nombre d'actions : " + actions.size() + "\n");

        long debut, fin;

        // ---------- DFS ----------
        DFSPlanner dfs = new DFSPlanner(etatInitial, actions, goal);
        dfs.activateNodeCount(true);
        debut = System.nanoTime();
        List<Action> dfsPlan = dfs.plan();
        fin = System.nanoTime();
        afficher("Test de DFS Planner", dfsPlan, debut, fin, dfs.getExploredNodes());

        // ---------- BFS ----------
        BFSPlanner bfs = new BFSPlanner(etatInitial, actions, goal);
        bfs.activateNodeCount(true);
        debut = System.nanoTime();
        List<Action> bfsPlan = bfs.plan();
        fin = System.nanoTime();
        afficher("Test de BFS Planner", bfsPlan, debut, fin, bfs.getExploredNodes());

        // ---------- Dijkstra ----------
        DijkstraPlanner dij = new DijkstraPlanner(etatInitial, actions, goal);
        dij.activateNodeCount(true);
        debut = System.nanoTime();
        List<Action> dijPlan = dij.plan();
        fin = System.nanoTime();
        afficher("Test de Dijkstra Planner", dijPlan, debut, fin, dij.getExploredNodes());

        // ---------- A* avec H1 (blocs mal placés) ----------
        AStarPlanner astar1 = new AStarPlanner(etatInitial, actions, goal, new MisplacedBHeuristic(vars, etatGoal));
        astar1.activateNodeCount(true);
        debut = System.nanoTime();
        List<Action> astar1Plan = astar1.plan();
        fin = System.nanoTime();
        afficher("Test de A* avec H1 (blocs mal placés)", astar1Plan, debut, fin, astar1.getExploredNodes());

        // ---------- A* avec H2 (piles mal placées) ----------
        AStarPlanner astar2 = new AStarPlanner(etatInitial, actions, goal, new MisplacedSHeuristic(vars, etatGoal));
        astar2.activateNodeCount(true);
        debut = System.nanoTime();
        List<Action> astar2Plan = astar2.plan();
        fin = System.nanoTime();
        afficher("Test de A* avec H2 (piles mal placées)", astar2Plan, debut, fin, astar2.getExploredNodes());

        // ---------- simulation graphique du plan BFS (1 action par seconde) ----------
        if (bfsPlan != null) {
            new BWGui(vars).play("Block World", etatInitial, bfsPlan);
        }
    }
}