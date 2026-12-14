package cp;


import java.util.Map;
import java.util.Set;

import modelling.Variable;
import modelling.Constraint;

/**
 * Implémentation partielle de Solver.
 * 
 * @author Moali & Talamalek
 */
public abstract class AbstractSolver implements Solver {
    protected Set<Variable> variables;
    protected Set<Constraint> constraints;
    
    /**
     * Construit un solveur pour le CSP donné.
     * 
     * @param variables   les variables du CSP
     * @param constraints les contraintes du CSP
     */
    public AbstractSolver(Set<Variable> variables, Set<Constraint> constraints) {
        this.variables = variables;
        this.constraints = constraints;
    }

    /**
     * Vérifie la cohérence locale d'une affectation partielle.
     * 
     * Une affectation est cohérente si toutes les contraintes dont
     * toutes les variables sont instanciées sont satisfaites.
     * 
     * @param partielInstantiation l'affectation partielle à vérifier
     * @return true si l'affectation est cohérente, false sinon
     */
    public boolean isConsistent(Map<Variable,Object> partielInstantiation){
        //verifier que les contraintes deja instanciees
        for (Constraint c : constraints) {
        // Vérifier si toutes les variables de la portée sont instanciées
        if (partielInstantiation.keySet().containsAll(c.getScope())) {
            // Si oui, évaluer la contrainte
            if (!c.isSatisfiedBy(partielInstantiation)) {
                return false;
            }
        }
    }
    return true;
    }
}