package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;

/**
 * 
 * Classe utilitaire pour la cohérence d'arc sur un CSP.
 * 
 * Fournit trois niveaux de filtrage :
 *  - enforceNodeConsistency(Map) : cohérence de nœud (contraintes unaires),
 *  - revise(Variable, Set, Variable, Set) : suppression des valeurs
 *    sans support dans un domaine voisin (contraintes binaires),
 *  - ac1(Map) : cohérence d'arc complète (NC + revise en boucle)
 * 
 * @author Moali & Talamalek
 */
public class ArcConsistency {

    private Set<Constraint> constraints;

    /**
     * Construit un objet de cohérence d'arc.
     * 
     * @param constraints les contraintes du CSP (unaires ou binaires)
     * @throws IllegalArgumentException si une contrainte n'est pas unaire ou binaire
     */
    public ArcConsistency(Set<Constraint> constraints) {
        if (constraints == null) {
            throw new IllegalArgumentException("constraints ne doit pas etre null");
        }
        for (Constraint c : constraints) {
            if (c.getScope().size() > 2) {
                throw new IllegalArgumentException("Ni unaire ni binaire");
            }
        }
        this.constraints = constraints;
    }

/**
 * Applique la cohérence de nœud : supprime les valeurs qui violent
 *  une contrainte unaire
 * 
 * Pour chaque variable, supprimer de son domaine les valeurs
 * qui violent au moins une contrainte unaire qui porte sur elle.
 * Et à la fin : retourner false si un domaine est devenu vide, true sinon.
 * on anticipe les conflits avant qu'ils n'arrivent
 * 
 * @param domains les domaines à filtrer(modifiés en place)
 * @return true si aucun domaine n'est vide, false sinon.
 */

    public boolean enforceNodeConsistency(Map<Variable, Set<Object>> domains) {
        //filtrer les domaines 

        for (Map.Entry<Variable, Set<Object>> entry : domains.entrySet()) {
            Variable var = entry.getKey();
            Set<Object> domainSet = entry.getValue();
            Set<Object> domainSetCopy = new HashSet<>(domainSet);
            for (Object value : domainSetCopy) {
                for (Constraint constraint : constraints) {
                    if (constraint.getScope().size() == 1 && constraint.getScope().contains(var)) {
                        Map<Variable, Object> instantiation = new HashMap<>();
                        instantiation.put(var, value);
                        if (!constraint.isSatisfiedBy(instantiation)) {
                            domainSet.remove(value);
                            break;
                        }
                    }
                }
            }
        }
     
        //verifier chaque domaine pour voir s'il est vide
        for (Map.Entry<Variable, Set<Object>> entry : domains.entrySet()) {
            //on recupere la valeur(le domaine)
            Set<Object> domainSet = entry.getValue();
            if (domainSet.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Réduit d1 en supprimant les valeurs qui n'ont aucun support
     * dans d2 (via les contraintes binaires entre v1 et v2).
     * 
     * @param var1 la première variable
     * @param domain1 son domaine (modifié en place)
     * @param var2 la seconde variable
     * @param domain2 son domaine
     * @return true si au moins une valeur a été supprimée
     */

    public boolean revise(Variable var1, Set<Object> domain1, Variable var2, Set<Object> domain2) {
        //au moins une valeur a ete supp pendant l'exec
        boolean removed = false;
        //copie du domaine de var1
        Set<Object> domainCopy = new HashSet<>(domain1);
        //pour chaque valeur du domaine de var1 ( copie )
        //on examine val1 une par une pour voir s'il a un support dans domain2
        for (Object value : domainCopy) {
            //on suppose que value n'a pas de support
            boolean hasSupport = false;
            //on cherche un value2 tel que (value, value2)
            //satisfait toutes les contraintes binaires entre var1 et var2
            for (Object value2 : domain2) {
                //on teste toutes les contraintes entre var1 et var2 
                // avant de conclure que (value, value2) est un support valide.
                boolean allConstraintsSatisfied = true;
                //on parcourt tous les contraintes 
                // avec if on filtre celles qui concernet (var1, var2)
                for (Constraint constraint : constraints) {

                    if (constraint.getScope().size() == 2 && constraint.getScope().contains(var1) && constraint.getScope().contains(var2)) {
                        //instanciation partielle de deux variables
                        // pour évaluer une contrainte binaire.    
                        Map<Variable, Object> instantiation = new HashMap<>();
                        instantiation.put(var1, value);
                        instantiation.put(var2, value2);
                        if (!constraint.isSatisfiedBy(instantiation)) {
                            allConstraintsSatisfied = false;
                            break;
                        }
                    }
                }
                if (allConstraintsSatisfied) {
                    hasSupport = true;
                    break;
                }
            }
            if (!hasSupport) {
                domain1.remove(value);
                removed = true;
            }
        }
        return removed;
    }


    /**
     * Applique la cohérence d'arc complète (NC + revise en boucle
     * jusqu'à stabilité).
     * 
     * Cette méthode :
     *   -Applique d'abord enforceNodeConsistency(Map) (contraintes unaires).
     *   -Répète revise(Variable, Set, Variable, Set) sur tous les couples
     *       de variables jusqu'à ce que plus aucune valeur ne puisse être supprimée.
     *   -Vérifie qu'aucun domaine n'est vide
     * 
     * @param domainSet les domaines à filtrer (modifiés en place)
     * @return true si aucun domaine n'est vide, false sinon
     */
    public boolean ac1(Map<Variable, Set<Object>> domainSet) {

    // D'abord, on filtre les contraintes unaires (cohérence de nœud).
    // Si un domaine est vide, on arrête tout de suite.
    if (!enforceNodeConsistency(domainSet)) {
        return false;
    }

    boolean change;

    // On répète tant que "revise" supprime des valeurs quelque part.
    do {
        change = false; // On suppose que rien ne va changer cette fois.

        // On teste toutes les paires de variables (v1, v2).
        for (Variable v1 : domainSet.keySet()) {
            for (Variable v2 : domainSet.keySet()) {
                
                // On ignore le cas où c'est la même variable.
                // Si "revise" supprime une valeur, on note qu'il faudra refaire un tour.
                if (!v1.equals(v2) && revise(v1, domainSet.get(v1), v2, domainSet.get(v2))) {
                    change = true;
                }
            }
        }
    } while (change); // On recommence si quelque chose a changé.

    //À la fin, on vérifie qu'aucun domaine n'est devenu vide.
    for (Set<Object> d : domainSet.values()) {
        if (d.isEmpty()) return false;
    }

    
    return true;
}


    
}
