package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Contraintes imposant une configuration régulière : dans chaque pile,
 * l'écart entre les numéros de deux blocs consécutifs est constant.
 *
 * Idée : si b est sur c, alors ce qui est sous c doit être le bloc 2c - b
 * (même écart), ou bien c est sur la table.
 *
 * @author Moali & Talamalek
 */
public class RegularConsts {

    /** Les variables du monde des blocs. */
    private final BWVars v;

    /**
     * Construit le générateur de contraintes.
     *
     * @param v les variables du monde des blocs
     */
    public RegularConsts(BWVars v) { this.v = v; }

    /**
     * Retourne les contraintes de régularité (une implication par couple de blocs).
     * Pour b sur c, on_c doit valoir une pile ou le bloc 2c - b (s'il existe).
     *
     * @return l'ensemble des contraintes
     */
    public Set<Constraint> getConstraints() {
        Set<Constraint> cs = new HashSet<>();
        int n = v.getNbBlocks();
        int m = v.getNbStacks();
        for (int b = 0; b < n; b++) {
            for (int c = 0; c < n; c++) {
                if (b == c) continue;
                Set<Object> allowed = new HashSet<>();
                for (int p = 0; p < m; p++) allowed.add(BWVars.stack(p));
                int below = 2 * c - b;
                if (below >= 0 && below < n && below != c) allowed.add(below);
                cs.add(new Implication(v.on(b), Set.of(c), v.on(c), allowed));
            }
        }
        return cs;
    }
}