package planning;

import java.util.*;
import modelling.Variable;

/**
 * Planificateur Dijkstra : recherche par coût minimal.
 * 
 * Algorithme :
 * - Explore toujours l'état avec la plus petite distance depuis l'initial.
 * - Utilise une PriorityQueue triée par distance.
 * - Trouve le plan de coût minimal.
 * 
 * @author MOALI & TALAMALEK
 */
public class DijkstraPlanner implements Planner {

    /** L'état initial du problème. */
    private final Map<Variable, Object> initialState;

    /** L'ensemble des actions disponibles. */
    private final Set<Action> actions;

    /** Le but à atteindre. */
    private final Goal goal;

    /** Nombre de nœuds explorés (sonde). */
    private int exploredNodes = 0;

    /** Indique si la sonde est active. */
    private boolean nodeCountActive = false;

    /**
     * Constructeur de DijkstraPlanner.
     * 
     * @param initialState l'état initial
     * @param actions l'ensemble des actions
     * @param goal le but
     */
    public DijkstraPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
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
        Map<Map<Variable, Object>, Double> distance = new HashMap<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();

        // File de priorité triée par distance
        PriorityQueue<Map<Variable, Object>> open = new PriorityQueue<>(
            Comparator.comparingDouble(state -> distance.get(state))
        );

        // Initialisation
        father.put(initialState, null);
        distance.put(initialState, 0.0);
        open.add(initialState);

        // Boucle principale
        while (!open.isEmpty()) {
            // Retirer l'état avec la plus petite distance
            Map<Variable, Object> instantiation = open.poll();

            if (nodeCountActive) exploredNodes++;

            // Vérifier si c'est le but
            if (goal.isSatisfiedBy(instantiation)) {
                return getDijkstraPlan(father, plan, instantiation);
            }

            // Explorer les actions
            for (Action action : actions) {
                if (action.isApplicable(instantiation)) {
                    Map<Variable, Object> next = action.successor(instantiation);

                    // Initialiser la distance à l'infini si nouveau
                    if (!distance.containsKey(next)) {
                        distance.put(next, Double.POSITIVE_INFINITY);
                    }

                    // Calculer le nouveau coût
                    double newDistance = distance.get(instantiation) + action.getCost();
                    
                    // Si on trouve un meilleur chemin
                    if (newDistance < distance.get(next)) {
                        distance.put(next, newDistance);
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
    private List<Action> getDijkstraPlan(Map<Map<Variable, Object>, Map<Variable, Object>> father, Map<Map<Variable, Object>, Action> plan, Map<Variable, Object> goalState) {

        List<Action> dijkstraPlan = new ArrayList<>();
        Map<Variable, Object> current = goalState;

        // Remonter la chaîne des parents
        while (father.get(current) != null) {
            dijkstraPlan.add(plan.get(current));
            current = father.get(current);
        }

        // Inverser le plan
        Collections.reverse(dijkstraPlan);
        return dijkstraPlan;
    }
}