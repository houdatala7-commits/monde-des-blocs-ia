package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Contraintes de base d'un monde des blocs valide (contraintes binaires).
 *
 * Ces contraintes n'empêchent pas les configurations circulaires : voir
 * RegularConsts et IncreasingConsts pour les contraintes additionnelles.
 *
 * @author Moali & Talamalek
 */
public class BWConsts {

    /** Les variables du monde des blocs. */
    private final BWVars v;

    /**
     * Construit le générateur de contraintes.
     *
     * @param v les variables du monde des blocs
     */
    public BWConsts(BWVars v) { this.v = v; }

    /**
     * Retourne l'ensemble des contraintes de base :
     *  1. deux blocs ne sont pas posés sur la même chose,
     *  2. si b est sur c, alors c est indéplaçable,
     *  3. si b est dans la pile p, alors p n'est pas libre.
     *
     * @return l'ensemble des contraintes
     */
    public Set<Constraint> getConstraints() {
        Set<Constraint> cs = new HashSet<>();
        int n = v.getNbBlocks();
        int m = v.getNbStacks();

        // 1. deux blocs ne sont pas sur la même chose
        for (int b = 0; b < n; b++)
            for (int c = b + 1; c < n; c++) //que b<c 
                cs.add(new DifferenceConstraint(v.on(b), v.on(c)));

        // 2. on_b = c  =>  fixed_c = true
        for (int b = 0; b < n; b++)
            for (int c = 0; c < n; c++)
                if (b != c)
                    cs.add(new Implication(v.on(b), Set.of(c), v.fixed(c), Set.of(true)));

        // 3. on_b = pile p  =>  free_p = false
        for (int b = 0; b < n; b++)
            for (int p = 0; p < m; p++)
                cs.add(new Implication(v.on(b), Set.of(BWVars.stack(p)), v.free(p), Set.of(false)));

        return cs;
    }
}