package cp;

import modelling.Variable;
import java.util.Map;
import java.util.Set;

/**
 *
 *Interface représentant une heuristique de choix de variable.
 *
 *Une implémentation doit retourner la "meilleure" variable à instancier
 *en premier parmi un ensemble de variables non instanciées, en
 *fonction des domaines courants.
 *
 * 
 * @author Moali & Talamalek
 */
public interface VariableHeuristic {
    /**
     * Sélectionne la meilleure variable à affecter selon l'heuristique.
     *
     * @param variables l'ensemble des variables candidates (les variables non encore instanciées)
     * @param domains   ensemble des valeurs encore possibles pour chaque variables 
     * @return la variable choisie par l'heuristique
     */
    Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains);
}