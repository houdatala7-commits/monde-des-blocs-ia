package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;

/**
 * Solveur CSP utilisant l'algorithme du Backtrack (recherche en profondeur
 * avec retour arrière).
 * 
 * Le Backtrack explore l'arbre de recherche en profondeur. À chaque nœud,
 * il choisit une variable non instanciée, essaie une valeur, vérifie la
 * cohérence locale, et récurse. Si aucune valeur ne mène à une solution,
 * il retourne en arrière.
 * 
 * @author Moali & Talamalek
 */
public class BacktrackSolver extends AbstractSolver {

    /**
     * Construit un solveur Backtrack pour le CSP donné.
     * 
     * @param variables   les variables du CSP
     * @param constraints les constraints du CSP
     */
    public BacktrackSolver(Set<Variable> variables, Set<Constraint> constraints) {
        super(variables, constraints);
    }

    /**
     * Résout le CSP avec l'algorithme du Backtrack.
     * 
     * @return une solution (affectation complète et valide), ou null
     */
    @Override
    public Map<Variable, Object> solve() {
        return backtrack(new HashMap<>(), new LinkedList<>(variables));
    }

    /**
     * Méthode récursive du Backtrack.
     * 
     * @param partial    l'affectation partielle courante
     * @param unassigned les variables non encore instanciées
     * @return une solution étendant partial, ou  null
     */
    private Map<Variable, Object> backtrack(Map<Variable, Object> partielSolution,
            List<Variable> partielNoInstantiation) {
        // cas de base si ya plus de variables à instancier
        if (partielNoInstantiation.isEmpty()) {
            return partielSolution;
        }

        // on choisit une variable dans la liste de vars non instanciées
        Variable x = partielNoInstantiation.remove(0);
        // on essaie pour chaque valeur du domaine{...}
        for (Object v : x.getDomain()) {
            // on travaille sur une copie (backtracing)
            Map<Variable, Object> newPartial = new HashMap<>(partielSolution);
            newPartial.put(x, v);

            // Vérifier la cohérence locale
            if (isConsistent(newPartial)) {
                // Récursion
                Map<Variable, Object> result = backtrack(newPartial, partielNoInstantiation);
                if (result != null) {
                    return result; // Solution trouvée
                }
            }
        }
        // Aucune valeur ne marche → backtrack
        partielNoInstantiation.add(0, x); // Remettre la variable
        return null;
    }

}