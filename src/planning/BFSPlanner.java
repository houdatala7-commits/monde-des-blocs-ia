package planning;

import java.util.*;
import modelling.Variable;

/**
 * Planificateur BFS : recherche en largeur.
 * 
 * Algorithme :
 * - Explore les états niveau par niveau (FIFO).
 * - Utilise une Queue pour gérer les états à explorer.
 * - Trouve le plan le plus court (si toutes les actions ont un cout unitaire).
 * 
 * @author MOALI & TALAMALEK
 */
public class BFSPlanner implements Planner {

    /** L'état initial du problème. */
    private final Map<Variable, Object> initialState;

    /** L'ensemble des actions disponibles. */
    private final Set<Action> actions;

    /** Le but à atteindre. */
    private final Goal goal;

    /** Indique si la sonde est active. */
    private boolean nodeCountActive = false;

    /** Nombre de noeuds explorés (sonde). */
    private int exploredNodes = 0;

    /**
     * Constructeur de BFSPlanner.
     * 
     * @param initialState l'état initial
     * @param actions l'ensemble des actions
     * @param goal le but
     */
    public BFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
    }

    /** Retourne l'état initial. */
    @Override
    public Map<Variable, Object> getInitialState() { return initialState; }

    /** Retourne l'ensemble des actions. */
    @Override
    public Set<Action> getActions() { return actions; }

    /** Retourne le but. */
    @Override
    public Goal getGoal() { return goal; }

    /**
     * Calcule un plan pour atteindre le but.
     * 
     * @return le plan (liste d'actions) ou null si aucun plan n'existe
     */
    @Override
    public List<Action> plan() {
        // Réinitialiser le compteur
        if (nodeCountActive) exploredNodes = 0;

        // Cas où l'état initial est déjà le but
        if (goal.isSatisfiedBy(initialState)) {
            return new ArrayList<>();
        }

        // Structures
        Queue<Map<Variable, Object>> open = new LinkedList<>();
        Set<Map<Variable, Object>> closed = new HashSet<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();

        // Initialisation
        open.add(initialState);
        father.put(initialState, null);

        // Boucle principale
        while (!open.isEmpty()) {
            // Retirer le premier état de la file (FIFO)
            Map<Variable, Object> currentState = open.poll();

            if (nodeCountActive) exploredNodes++;

            closed.add(currentState);

            // Explorer les actions
            for (Action action : actions) {
                if (action.isApplicable(currentState)) {
                    Map<Variable, Object> nextState = action.successor(currentState);

                    // Si l'état n'a pas été visité
                    if (!closed.contains(nextState) && !open.contains(nextState)) {
                        father.put(nextState, currentState);
                        plan.put(nextState, action);

                        // Vérifier si c'est le but
                        if (goal.isSatisfiedBy(nextState)) {
                            return getBFSPlan(father, plan, nextState);
                        }

                        open.add(nextState);
                    }
                }
            }
        }

        return null;  // Pas de solution
    }

    /**
     * Reconstruit le plan à partir des parents et des actions.
     * 
     * @param father la map des parents
     * @param plan la map des actions
     * @param goalState l'état but
     * @return le plan (liste d'actions)
     */
    private List<Action> getBFSPlan(Map<Map<Variable, Object>, Map<Variable, Object>> father, Map<Map<Variable, Object>, Action> plan, Map<Variable, Object> goalState) {

        List<Action> bfsPlan = new ArrayList<>();
        Map<Variable, Object> current = goalState;

        // Remonter la chaîne des parents jusqu'à l'état initial
        while (father.get(current) != null) {
            bfsPlan.add(plan.get(current));
            current = father.get(current);
        }

        // Inverser le plan (on l'a construit à l'envers)
        Collections.reverse(bfsPlan);
        return bfsPlan;
    }

    /**
     * Active ou désactive la sonde de comptage.
     * 
     * @param activate true pour activer, false pour désactiver
     */
    public void activateNodeCount(boolean activate) {
        this.nodeCountActive = activate;
    }

    /**
     * Retourne le nombre de noeuds explorés.
     * 
     * @return le nombre de noeuds
     */
    public int getExploredNodes() {
        return exploredNodes;
    }
}