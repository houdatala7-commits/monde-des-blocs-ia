package modelling;

import java.util.Set;
import java.util.HashSet;
import java.util.Map;

/**
 * Contrainte unaire : v appartient à S.
 * 
 * Cette contrainte est satisfaite si la valeur de v dans
 * l'instanciation appartient à l'ensemble S (domain).
 * 
 * @author Moali & Talamalek
 */
public class UnaryConstraint implements Constraint {

    /** La variable concernee. */
    private Variable v;

    /** L'ensemble des valeurs autorisées pour v. */
    private Set<Object> domain;

    /**
     * Constructeur de UnaryConstraint.
     * 
     * @param v la variable
     * @param domain l'ensemble des valeurs autorisées
     */
    public UnaryConstraint(Variable v, Set<Object> domain) {
        this.v = v;
        this.domain = domain;
    }

    /**
     * Retourne le scope de la contrainte : {v}.
     * 
     * @return l'ensemble des variables concernées
     */
    @Override
    public Set<Variable> getScope() {
        Set<Variable> scope = new HashSet<>();
        scope.add(v);
        return scope;
    }

    /**
     * Vérifie si la valeur de v appartient à l'ensemble domain.
     * 
     * @param instanciation l'instanciation à vérifier
     * @return true si v ∈ domain, false sinon
     * @throws IllegalArgumentException si l'instanciation est incomplète
     */
    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> instanciation) {
        // Vérifier que v est dans l'instanciation
        if (!instanciation.containsKey(v)) {
            throw new IllegalArgumentException("Instanciation incomplete");
        }
        
        // Récupérer la valeur de v
        Object valeurV = instanciation.get(v);
        
        // Satisfaite si la valeur est dans domain
        return domain.contains(valeurV);
    }
}