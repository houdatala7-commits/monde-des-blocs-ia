package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Contraintes imposant une configuration à une seule pile : impose que tous 
 * les blocs soient dans la pile 0 (ou empilés les uns sur les autres).
 *
 * Ces contraintes seules n'empêchent pas les configurations circulaires
 * (le bloc 1 sur le bloc 2 et le bloc 2 sur le bloc 1 restent possibles).
 *
 * @author Moali & Talamalek
 */
public class OnePileConsts {

    /** Les variables du monde des blocs. */
    private final BWVars v;

    /**
     * Construit le générateur de contraintes.
     *
     * @param v les variables du monde des blocs
     */
    public OnePileConsts(BWVars v) { this.v = v; }

    /**
     * Retourne les contraintes de pile unique (une contrainte unaire par bloc) :
     * on_b appartient aux blocs (sauf b) ou à la pile 0, mais jamais aux autres piles.
     *
     * @return l'ensemble des contraintes
     */
    public Set<Constraint> getConstraints() {
        Set<Constraint> cs = new HashSet<>();
        int n = v.getNbBlocks();
        for (int b = 0; b < n; b++) {
            Set<Object> ok = new HashSet<>();
            for (int c = 0; c < n; c++) {
                if (c != b) ok.add(c);
            }
            ok.add(BWVars.stack(0));
            cs.add(new UnaryConstraint(v.on(b), ok));
        }
        return cs;
    }
}