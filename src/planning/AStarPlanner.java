package planning;

import java.util.*;
import modelling.Variable;

/**
 * Planificateur A* (A-Star).
 * 
 * Algorithme :
 * - f(n) = g(n) + h(n)
 * - g(n) : coût réel pour atteindre n depuis l'initial
 * - h(n) : estimation du coût de n jusqu'au but (heuristique)
 * 
 * Utilise une PriorityQueue triée par f(n).
 * 
 * @author MOALI & TALAMALEK
 */
public class AStarPlanner implements Planner {

    /** L'état initial du problème. */
    private final Map<Variable, Object> initialState;

    /** L'ensemble des actions disponibles. */
    private final Set<Action> actions;

    /** Le but à atteindre. */
    private final Goal goal;

    /** L'heuristique utilisée pour estimer le coût restant. */
    private final Heuristic heuristic;

    /** Nombre de noeuds explorés (sonde). */
    private int exploredNodes = 0;

    /** Indique si la sonde est active. */
    private boolean nodeCountActive = false;

    /**
     * Constructeur de AStarPlanner.
     * 
     * @param initialState l'état initial
     * @param actions l'ensemble des actions
     * @param goal le but
     * @param heuristic l'heuristique
     */
    public AStarPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal,Heuristic heuristic) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
        this.heuristic = heuristic;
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

    /**
     * Calcule un plan pour atteindre le but.
     * 
     * @return le plan (liste d'actions) ou null si aucun plan n'existe
     */
    @Override
    public List<Action> plan() {
        // Réinitialiser le compteur
        if (nodeCountActive) exploredNodes = 0;

        // Structures
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Double> distance = new HashMap<>();
        Map<Map<Variable, Object>, Double> value = new HashMap<>();
        
        // File de priorité triée par f(n) = g(n) + h(n)
        PriorityQueue<Map<Variable, Object>> open = new PriorityQueue<>(
            Comparator.comparingDouble(state -> value.get(state))
        );

        // Initialisation
        father.put(initialState, null);
        distance.put(initialState, 0.0);
        value.put(initialState, (double) heuristic.estimate(initialState));
        open.add(initialState);

        // Boucle principale
        while (!open.isEmpty()) {
            // Choisir l'état avec la plus petite valeur f (avec poll)
            Map<Variable, Object> instantiation = open.poll();

            if (nodeCountActive) exploredNodes++;

            // Vérifier si c'est le but
            if (goal.isSatisfiedBy(instantiation)) {
                return getAStarPlan(father, plan, instantiation);
            }

            // Explorer les actions
            for (Action action : actions) {
                if (action.isApplicable(instantiation)) {
                    Map<Variable, Object> next = action.successor(instantiation);

                    // Initialiser la distance à l'infini si nouveau
                    if (!distance.containsKey(next)) {
                        distance.put(next, Double.POSITIVE_INFINITY);
                    }

                    // Calculer le nouveau coût g(n)
                    double newDistance = distance.get(instantiation) + action.getCost();
                    
                    // Si on trouve un meilleur chemin
                    if (newDistance < distance.get(next)) {
                        distance.put(next, newDistance);
                        value.put(next, newDistance + heuristic.estimate(next));
                        father.put(next, instantiation);
                        plan.put(next, action);
                        
                        // Retirer et ré-ajouter pour mettre à jour la priorité
                        open.remove(next);
                        open.add(next);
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
    private List<Action> getAStarPlan(Map<Map<Variable, Object>, Map<Variable, Object>> father, Map<Map<Variable, Object>, Action> plan, Map<Variable, Object> goalState) {

        List<Action> aStarPlan = new ArrayList<>();
        Map<Variable, Object> current = goalState;

        // Remonter la chaîne des parents jusqu'à l'état initial
        while (father.get(current) != null) {
            aStarPlan.add(plan.get(current));
            current = father.get(current);
        }

        // Inverser le plan (on l'a construit à l'envers)
        Collections.reverse(aStarPlan);
        return aStarPlan;
    }
}