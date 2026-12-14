package planning;

import java.util.*;
import modelling.Variable;

/**
 * Interface représentant un planificateur.
 * 
 * Un planificateur est dédié à la résolution d'un problème
 * (état initial, actions, but) et fournit une méthode pour
 * calculer un plan.
 * 
 * @author MOALI & TALAMALEK
 */
public interface Planner {

    /**
     * Calcule un plan pour atteindre le but depuis l'état initial.
     * 
     * @return le plan (liste d'actions) ou null si aucun plan n'existe
     */
    List<Action> plan();

    /**
     * Retourne l'état initial du problème.
     * 
     * @return l'état initial
     */
    Map<Variable, Object> getInitialState();

    /**
     * Retourne l'ensemble des actions disponibles.
     * 
     * @return l'ensemble des actions
     */
    Set<Action> getActions();

    /**
     * Retourne le but à atteindre.
     * 
     * @return le but
     */
    Goal getGoal();
}