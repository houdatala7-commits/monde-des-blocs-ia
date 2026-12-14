package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Contraintes imposant une alternance de piles vides et non vides :
 * deux piles consécutives n'ont jamais le même statut(vide/non vide).
 *
 * La contrainte porte sur free_p : si free_p vaut true, la pile p est vide.
 * Mais free_p peut valoir false pour une pile vide, car les contraintes de
 * base ne forcent pas ce sens-là.
 *
 * @author Moali & Talamalek
 */
public class AlternatingConsts {

    /** Les variables du monde des blocs. */
    private final BWVars v;

    /**
     * Construit le générateur de contraintes.
     *
     * @param v les variables du monde des blocs
     */
    public AlternatingConsts(BWVars v) { this.v = v; }

    /**
     * Retourne les contraintes d'alternance (une contrainte de différence
     * entre free_p et free_(p+1) pour chaque couple de piles consécutives).
     *
     * @return l'ensemble des contraintes
     */
    public Set<Constraint> getConstraints() {
        Set<Constraint> cs = new HashSet<>();
        int m = v.getNbStacks();
        for (int p = 0; p < m - 1; p++) {
            cs.add(new DifferenceConstraint(v.free(p), v.free(p + 1)));
        }
        return cs;
    }
}