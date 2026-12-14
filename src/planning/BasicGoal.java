package planning;

import java.util.*;
import modelling.Variable;

/**
 * But basique.
 * 
 * Un but basique est défini par une instanciation partielle
 * Et il est satisfait si l'état contient
 * toutes les variables de cette instanciation avec les bonnes valeurs.
 * 
 * @author MOALI & TALAMALEK
 */
public class BasicGoal implements Goal {

    /** L'instanciation partielle qui définit le but. */
    private final Map<Variable, Object> partialInstantiation;

    /**
     * Constructeur de BasicGoal.
     * 
     * @param partialInstantiation l'instanciation partielle du but
     */
    public BasicGoal(Map<Variable, Object> partialInstantiation) {
        this.partialInstantiation = partialInstantiation;
    }

    /**
     * Vérifie si un état satisfait le but.
     * 
     * Le but est satisfait si toutes les variables de l'instanciation
     * partielle sont présentes dans l'état avec les mêmes valeurs.
     * 
     * @param state l'état à vérifier
     * @return true si le but est satisfait, false sinon
     */
    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> state) {
        // Parcourir toutes les variables du but
        for (Variable v : partialInstantiation.keySet()) {
            Object value1 = partialInstantiation.get(v);  // Valeur attendue
            Object value2 = state.get(v);                  // Valeur dans l'état
            
            // Si la variable n'est pas dans l'état ou a une valeur différente
            if (value1 == null || !value1.equals(value2)) {
                return false;
            }
        }
        return true;
    }
}