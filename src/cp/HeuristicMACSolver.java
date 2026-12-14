package cp;

import modelling.Variable;
import modelling.Constraint;
import java.util.*;

/**
 * MACSolver qui utilise les deux heuristiques pour choisir la variable
 * et l'ordre des valeurs.
 *
 * @author Moali & Talamalek
 */
public class HeuristicMACSolver extends AbstractSolver {

    private ArcConsistency arcConsistency;
    private VariableHeuristic variableHeuristic;
    private ValueHeuristic valueHeuristic;

    /**
     * Construit un solveur MAC guidé par des heuristiques.
     *
     * @param variables         l'ensemble des variables du problème
     * @param constraints       l'ensemble des contraintes du problème
     * @param variableHeuristic l'heuristique de choix de variable
     * @param valueHeuristic    l'heuristique d'ordre des valeurs
     */
    public HeuristicMACSolver(Set<Variable> variables, Set<Constraint> constraints,
                              VariableHeuristic variableHeuristic,
                              ValueHeuristic valueHeuristic) {
        super(variables, constraints);
        this.arcConsistency = new ArcConsistency(constraints);
        this.variableHeuristic = variableHeuristic;
        this.valueHeuristic = valueHeuristic;
    }

    /**
     * Résout le problème par MAC guidé par les heuristiques.
     *
     * @return une solution complète, ou null si le problème est insatisfiable
     */
    @Override
    public Map<Variable, Object> solve() {
        // 1. Copier les domaines initiaux
        Map<Variable, Set<Object>> domains = new HashMap<>();
        for (Variable v : variables) {
            domains.put(v, new HashSet<>(v.getDomain()));
        }

        // 2. Lancer la récursion
        return mac(new HashMap<>(), new HashSet<>(variables), domains);
    }

    /**
     * Recherche récursive avec maintien de la cohérence d'arc et heuristiques.
     *
     * @param partial    affectation partielle courante
     * @param unassigned ensemble des variables non encore instanciées
     * @param domains    domaines courants
     * @return une solution étendant partial, ou null s'il n'y en a pas
     */
    private Map<Variable, Object> mac(Map<Variable, Object> partial, Set<Variable> unassigned,
                                      Map<Variable, Set<Object>> domains) {

        // Condition d'arrêt
        if (unassigned.isEmpty()) {
            return partial;
        }

        // Filtrage arc-cohérence
        Map<Variable, Set<Object>> newDomains = copyDomains(domains);
        if (!arcConsistency.ac1(newDomains)) {
            return null;
        }

        // Choix de la variable (HEURISTIQUE)
        Variable xi = variableHeuristic.best(unassigned, newDomains);
        unassigned.remove(xi);

        // Choix de l'ordre des valeurs (HEURISTIQUE)
        List<Object> orderedValues = valueHeuristic.ordering(xi, newDomains.get(xi));

        // Essayer chaque valeur dans l'ordre
        for (Object vi : orderedValues) {
            Map<Variable, Object> n = new HashMap<>(partial);
            n.put(xi, vi);

            if (isConsistent(n)) {
                Map<Variable, Object> r = mac(n, unassigned, newDomains);
                if (r != null)
                    return r;
            }
        }

        // Backtrack
        unassigned.add(xi);
        return null; // échec
    }

    /**
     * Copie profonde des domaines.
     *
     * @param domains les domaines à copier
     * @return une copie indépendante des domaines
     */
    private Map<Variable, Set<Object>> copyDomains(Map<Variable, Set<Object>> domains) {
        Map<Variable, Set<Object>> copy = new HashMap<>();
        for (Map.Entry<Variable, Set<Object>> e : domains.entrySet()) {
            copy.put(e.getKey(), new HashSet<>(e.getValue()));
        }
        return copy;
    }
}