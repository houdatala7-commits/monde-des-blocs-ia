package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Contraintes imposant une configuration croissante : un bloc ne peut être
 * posé que sur un bloc de numéro plus petit, ou directement sur la table.
 *
 * Une configuration croissante ne peut pas être circulaire.
 *
 * @author Moali & Talamalek
 */
public class IncreasingConsts {

    /** Les variables du monde des blocs. */
    private final BWVars v;

    /**
     * Construit le générateur de contraintes.
     *
     * @param v les variables du monde des blocs
     */
    public IncreasingConsts(BWVars v) { this.v = v; }

    /**
     * Retourne les contraintes de croissance (une contrainte unaire par bloc) :
     * on_b appartient aux piles (valeurs négatives) et aux blocs 0, ..., b-1.
     *
     * @return l'ensemble des contraintes
     */
    public Set<Constraint> getConstraints() {
        Set<Constraint> cs = new HashSet<>();
        int n = v.getNbBlocks();
        int m = v.getNbStacks();
        for (int b = 0; b < n; b++) {
            Set<Object> ok = new HashSet<>();
            for (int val = -m; val < b; val++) {
                ok.add(val);
            }
            cs.add(new UnaryConstraint(v.on(b), ok));
        }
        return cs;
    }
}