package modelling;


import java.util.Map;
import java.util.Set;
import java.util.HashSet;


/**
 * Contrainte de différence : v1 != v2.
 * 
 * Cette contrainte est satisfaite si les deux variables ont
 * des valeurs différentes dans l'instanciation.
 * 
 * @author Moali & Talamalek
 */
public class DifferenceConstraint implements Constraint {

    /** La premiere variable. */
    private  Variable v1;

    /** La deuxième variable. */
    private  Variable v2;


    /**
     * Constructeur de DifferenceConstraint.
     * 
     * @param v1 la première variable
     * @param v2 la deuxième variable
     */
    public DifferenceConstraint(Variable v1, Variable v2) {
        this.v1 = v1;
        this.v2 = v2;
    }


    /**
     * Retourne le scope de la contrainte : {v1, v2}.
     * 
     * @return l'ensemble des variables concernées
     */
    public Set<Variable> getScope(){
        // HashSet pour gerer le cas ou v1 == v2 (pas de doublons)
        Set<Variable> scope = new HashSet<>();//ens vide
        scope.add(v1);
        scope.add(v2);
        return scope;
    }

        /**
     * Vérifie si les deux variables ont des valeurs différentes.
     * 
     * @param instanciation l'instanciation à vérifier
     * @return true si v1 != v2, false sinon
     * @throws IllegalArgumentException si l'instanciation est incomplète
     */
    public boolean isSatisfiedBy(Map<Variable, Object> instanciation){

        // Vérifier que les deux variables sont dans l'instanciation
        if(!instanciation.containsKey(v1) || !instanciation.containsKey(v2)){
            throw new IllegalArgumentException("Instanciation incomplete");
        }

        // Satisfaite si les valeurs sont différentes
        return !instanciation.get(v1).equals(instanciation.get(v2));

    }

}

