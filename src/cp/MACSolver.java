package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;

/**
 * MACSolver est un Backtrack qui, à chaque nœud,
 * copie les domaines, lance ac1 pour les filtrer,
 * puis essaie chaque valeur du domaine filtré en récursion,
 * et remet la variable en cas d'échec.
 *
 * @author Moali & Talamalek
 */
public class MACSolver extends AbstractSolver {

    // ArcConsistency encapsule les contraintes et les méthodes de filtrage
    // (enforceNodeConsistency, revise, ac1).
    private ArcConsistency arcConsistency;

    /**
     * Construit un solveur MAC pour un couple (variables, contraintes).
     *
     * @param variables   l'ensemble des variables du problème
     * @param constraints l'ensemble des contraintes du problème
     */
    public MACSolver(Set<Variable> variables, Set<Constraint> constraints) {
        super(variables, constraints);
        this.arcConsistency = new ArcConsistency(constraints);
    }

    /**
     * Résout le problème en maintenant la cohérence d'arc à chaque nœud.
     *
     * @return une solution complète, ou null si le problème est insatisfiable
     */
    @Override
    public Map<Variable, Object> solve() {
        // 1. Créer une copie des domaines initiaux
        Map<Variable, Set<Object>> domains = new HashMap<>();
        for (Variable v : variables) {
            domains.put(v, new HashSet<>(v.getDomain()));
        }

        // 2. Lancer la récursion
        return mac(new HashMap<>(), new LinkedList<>(variables), domains);
    }

    /**
     * Recherche récursive avec maintien de la cohérence d'arc.
     *
     * @param partial    affectation partielle courante
     * @param unassigned liste des variables non encore instanciées
     * @param domains    domaines courants (seront copiés avant filtrage)
     * @return une solution étendant partial, ou null s'il n'y en a pas
     */
    private Map<Variable, Object> mac(Map<Variable, Object> partial,
                                      List<Variable> unassigned,
                                      Map<Variable, Set<Object>> domains) {

        // Condition d'arrêt
        if (unassigned.isEmpty()) {
            return partial;
        }

        // Filtrage arc-cohérence
        // On copie les domaines AVANT ac1 (car ac1 modifie en place)
        Map<Variable, Set<Object>> newDomains = copyDomains(domains);
        if (!arcConsistency.ac1(newDomains)) {
            return null;  // Échec : un domaine est vide
        }

        // Choisir une variable
        Variable xi = unassigned.remove(0);

        // Essayer chaque valeur du domaine filtré
        for (Object vi : newDomains.get(xi)) {
            Map<Variable, Object> n = new HashMap<>(partial);
            n.put(xi, vi);

            // Vérifie que n satisfait les contraintes déjà instanciées.
            if (isConsistent(n)) {

                // Récursion avec les domaines filtrés
                Map<Variable, Object> r = mac(n, unassigned, newDomains);
                if (r != null) return r;
            }
        }

        // Backtrack
        // Si aucune valeur de xi n'a mené à une solution
        unassigned.add(0, xi);
        return null;
    }

    /**
     * Copie profonde des domaines.
     * Car ac1 modifie les domaines en place ; le but est que chaque branche
     * de l'arbre de recherche ait ses propres domaines.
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