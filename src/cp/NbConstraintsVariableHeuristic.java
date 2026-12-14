package cp;

import modelling.Variable;
import modelling.Constraint;
import java.util.*;

/**
 * Choisir la variable qui apparaît dans le plus (ou le moins) de contraintes.
 *
 * @author Moali & Talamalek
 */
public class NbConstraintsVariableHeuristic implements VariableHeuristic {

    private Set<Constraint> constraints;
    private boolean most;  // true = plus de contraintes, false = moins

    /**
     * Construit l'heuristique.
     *
     * @param constraints l'ensemble des contraintes du problème
     * @param most        true pour préférer les variables dans le plus de
     *                    contraintes, false pour celles dans le moins
     */
    public NbConstraintsVariableHeuristic(Set<Constraint> constraints, boolean most) {
        this.constraints = constraints;
        this.most = most;
    }

    /**
     * Sélectionne la variable apparaissant dans le plus (ou le moins) de
     * contraintes.
     *
     * @param variables les variables candidates
     * @param domains   les domaines courants 
     * @return la variable choisie
     */
    @Override
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains) {
        Variable bestVar = null; // aucune var est choisie pour l'instant
        int bestCount = most ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (Variable v : variables) {
            // Compter combien de contraintes contiennent cette variable
            int count = 0;
            for (Constraint c : constraints) {
                if (c.getScope().contains(v)) {
                    count++;
                }
            }

            // Mettre à jour le meilleur
            if (most && count > bestCount) {
                bestCount = count;
                bestVar = v;
            } else if (!most && count < bestCount) {
                bestCount = count;
                bestVar = v;
            }
        }
        return bestVar;
    }
}