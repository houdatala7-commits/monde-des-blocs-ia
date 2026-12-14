package planning;

import java.util.*;
import modelling.Variable;

/**
 * Planificateur DFS : recherche en profondeur récursive.
 * 
 * Algorithme :
 * - Explore une branche jusqu'au bout avant de revenir en arrière.
 * - Utilise la récursion pour explorer les états.
 * - Ne garantit pas le plan le plus court.
 * 
 *  @author MOALI & TALAMALEK
 */
public class DFSPlanner implements Planner {

    /** L'état initial du problème. */
    private Map<Variable, Object> initialState;

    /** L'ensemble des actions disponibles. */
    private Set<Action> actions;

    /** Le but à atteindre. */
    private Goal goal;

    /** Nombre de noeuds explorés (sonde). */
    private int exploredNodes = 0;

    /** Indique si la sonde est active. */
    private boolean nodeCountActive = false;

    /**
     * Constructeur de DFSPlanner.
     * 
     * @param initialState l'état initial
     * @param actions l'ensemble des actions
     * @param goal le but
     */
    public DFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
    }

    /** Retourne l'état initial. */
    @Override
    public Map<Variable, Object> getInitialState() {
        return initialState;
    }

    /** Retourne l'ensemble des actions. */
    @Override
    public Set<Action> getActions() {
        return actions;
    }

    /** Retourne le but. */
    @Override
    public Goal getGoal() {
        return goal;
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
        
        Set<Map<Variable, Object>> visited = new HashSet<>();
        List<Action> plan = new ArrayList<>();
        
        return dfs(initialState, visited, plan);
    }

    /**
     * Méthode récursive de recherche en profondeur.
     * 
     * @param state l'état courant
     * @param visited l'ensemble des états déjà visités
     * @param plan le plan en construction
     * @return le plan complet ou null si pas de solution
     */
    public List<Action> dfs(Map<Variable, Object> state, Set<Map<Variable, Object>> visited, List<Action> plan) {
        // Compter le noeud exploré
        if (nodeCountActive) exploredNodes++;
        
        // Cas de base : but atteint
        if (goal.isSatisfiedBy(state)) {
            return new ArrayList<>(plan);
        }

        // Marquer l'état comme visité
        visited.add(state);

        // Explorer les actions
        for (Action action : actions) {
            if (action.isApplicable(state)) {
                Map<Variable, Object> nextState = action.successor(state);
                
                if (!visited.contains(nextState)) {
                    
                    // Ajouter l'action au plan
                    plan.add(action);
                    
                    // Appel récursif
                    List<Action> subplan = dfs(nextState, visited, plan);
                    if (subplan != null) {
                        return subplan;
                    }
                    
                    // Backtracking => retirer la dernière action
                    plan.remove(plan.size() - 1);
                }
            }
        }
        return null;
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