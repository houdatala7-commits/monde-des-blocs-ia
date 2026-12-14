package modelling;

import java.util.Set;
import java.util.HashSet;
import java.util.Map;

/**
 * Contrainte d'implication : (v1 ∈ S1) -> (v2 ∈ S2).
 * 
 * Cette contrainte est satisfaite si, dès qu'une valeur de S1 est
 * affectée à v1, une valeur de S2 est affectée à v2.
 * 
 * Logique : (A -> B) équivaut a (!A || B).
 * 
 * @author Moali & Talamalek
 */
public class Implication implements Constraint {

    /** La première variable */
    private Variable var1;

    /** La deuxième variable */
    private Variable var2;

    /** L'ensemble s1 (valeurs de var1 qui déclenchent l'implication). */
    private Set<Object> s1;

    /** L'ensemble s2 (valeurs attendues de var2). */
    private Set<Object> s2;

    /**
     * Constructeur de Implication.
     * 
     * @param var1 la première variable 
     * @param s1 l'ensemble s1
     * @param var2 la deuxième variable 
     * @param s2 l'ensemble s2
     */
    public Implication(Variable var1, Set<Object> s1, Variable var2, Set<Object> s2) {
        this.var1 = var1;
        this.s1 = s1;
        this.var2 = var2;
        this.s2 = s2;
    }

    /**
     * Retourne le scope de la contrainte : {var1, var2}.
     * 
     * @return l'ensemble des variables concernées
     */
    @Override
    public Set<Variable> getScope() {
        // HashSet pour gerer le cas ou var1 == var2 (pas de doublons)
        Set<Variable> scope = new HashSet<>();
        scope.add(var1);
        scope.add(var2);
        return scope;
    }

    /**
     * Vérifie si l'implication est satisfaite.
     * 
     * (var1 ∈ s1) -> (var2 ∈ s2) est vrai si var1 n'est pas dans s1
     * OU si var2 est dans s2.
     * 
     * @param instanciation l'instanciation à vérifier
     * @return true si l'implication est satisfaite, false sinon
     * @throws IllegalArgumentException si l'instanciation est incomplète
     */
    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> instanciation) {
        // Verifier que les deux variables sont dans l'instanciation
        if (!instanciation.containsKey(var1) || !instanciation.containsKey(var2)) {
            throw new IllegalArgumentException("Instanciation incomplete");
        }

        // Recuperer les valeurs
        Object valeurV1 = instanciation.get(var1);
        Object valeurV2 = instanciation.get(var2);

        // (A -> B) = (!A || B)
        return !s1.contains(valeurV1) || s2.contains(valeurV2);
    }
}