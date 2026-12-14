package planning;

import modelling.Variable;
import java.util.*;

/**
 * Action basique.
 * 
 * Une action basique est définie par :
 * - une précondition (instanciation partielle)
 * - un effet (instanciation partielle)
 * - un cout (entier)
 * 
 * L'action est applicable si l'état contient toutes les variables
 * de la précondition avec les bonnes valeurs.
 * 
 * @author MOALI & TALAMALEK
 */
public class BasicAction implements Action{

    /** La précondition : ce qui doit être vrai pour appliquer l'action. */
    private Map<Variable, Object> precondition;

    /** L'effet : ce qui change après application de l'action. */
    private Map<Variable, Object> effect;

    /** Le coût de l'action. */
    private int cost;

    /**
     * Constructeur de BasicAction.
     * 
     * @param precondition la précondition
     * @param effect l'effet
     * @param cost le cout
     */
    public BasicAction(Map<Variable, Object> precondition, Map<Variable, Object> effect, int cost){
        this.precondition =precondition;
        this.effect = effect;
        this.cost = cost;
    }

    /**
     * Vérifie si l'action est applicable dans un état donné.
     * 
     * L'action est applicable si toutes les variables de la précondition
     * sont présentes dans l'état avec les mêmes valeurs.
     * 
     * @param state l'état courant
     * @return true si l'action est applicable, false sinon
     */
    @Override
    public boolean isApplicable(Map<Variable,Object> state){
        // Vérifie que l'état contient toutes les paires (variable, valeur) de la précondition
        return state.entrySet().containsAll(precondition.entrySet());
    }

    /**
     * Applique l'action et retourne le nouvel état.
     * 
     * Le nouvel état est une copie de l'état actuel où les variables
     * de l'effet prennent leurs nouvelles valeurs.
     * 
     * @param state l'état courant
     * @return le nouvel état
     */
    @Override
    public Map<Variable,Object> successor(Map<Variable, Object> state){
        Map<Variable, Object> newState = new HashMap<>(state);//copie l'etat actuel
        newState.putAll(effect);//applique les effets
        return newState;

    }
   
    /**
     * Retourne le coût de l'action.
     * 
     * @return le coût
     */
    @Override
    public int getCost() {
        return cost;
    }
    /**
     * Retourne une représentation textuelle de l'action(Demo).
     * 
     * @return l'effet de l'action sous forme de chaîne
     */
    @Override
    public String toString() {
        return effect.toString();
    }




}




















