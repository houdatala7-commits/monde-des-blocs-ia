package cp;

import modelling.Variable;
import java.util.Map;
import java.util.Set;

/**
 * Choisir la variable avec le plus petit (ou plus grand) domaine.
 *
 * @author Moali  & Talamalek
 */
public class DomainSizeVariableHeuristic implements VariableHeuristic {

    private boolean greatest;  // true = plus grand domaine, false = plus petit

    /**
     * Construit l'heuristiqueselon la taille demander sur les domains 
     *
     * @param greatest true pour préférer les variables au plus grand domaine, false pour celles au plus petit domaine
     */
    public DomainSizeVariableHeuristic(boolean greatest) {
        this.greatest = greatest;
    }

    /**
     * Sélectionne la variable dont le domaine est le plus petit (ou le plus grand).
     *
     * @param variables les variables candidates
     * @param domains   les domaines courants de chaque variable
     * @return la variable choisie
     */
    @Override
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains) {
        Variable bestVar = null;
        int bestSize = greatest ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (Variable v : variables) {
            int size = domains.get(v).size();
            if (greatest && size > bestSize) {
                bestSize = size;
                bestVar = v;
            } else if (!greatest && size < bestSize) {
                bestSize = size;
                bestVar = v;
            }
        }
        return bestVar;
    }
}