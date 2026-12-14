package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Démonstration des contraintes : pour quelques configurations, affiche si
 * elles sont valides, régulières, croissantes, à une seule pile et/ou
 * alternées.
 *
 * @author Moali & Talamalek
 */
public class ConstsDemo {

    /**
     * Vérifie qu'une instanciation satisfait toutes les contraintes données.
     *
     * @param cs les contraintes à tester
     * @param s l'instanciation à vérifier
     * @return true si toutes les contraintes sont satisfaites, false sinon
     */
    private static boolean satisfait(Set<Constraint> cs, Map<Variable, Object> s) {
        for (Constraint c : cs) {
            if (!c.isSatisfiedBy(s)) return false;
        }
        return true;
    }

    /**
     * Affiche les propriétés d'une configuration.
     *
     * @param v les variables du monde des blocs
     * @param nom le nom de la configuration
     * @param cfg la liste des piles (du bas vers le haut)
     * @param base les contraintes de base
     * @param reg les contraintes de régularité
     * @param inc les contraintes de croissance
     * @param onePile les contraintes de pile unique
     * @param alt les contraintes d'alternance
     */
    private static void tester(BWVars v, String nom, List<List<Integer>> cfg, Set<Constraint> base, Set<Constraint> reg, Set<Constraint> inc, Set<Constraint> onePile, Set<Constraint> alt) {
        Map<Variable, Object> s = v.getState(cfg);
        System.out.println(nom + " : " + cfg);
        System.out.println("  valide     : " + satisfait(base, s));
        System.out.println("  reguliere  : " + satisfait(reg, s));
        System.out.println("  croissante : " + satisfait(inc, s));
        System.out.println("  une pile   : " + satisfait(onePile, s));
        System.out.println("  alternee   : " + satisfait(alt, s));
    }

    /**
     * Point d'entrée : teste six configurations.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        int n = 6, m = 3;
        BWVars v = new BWVars(n, m);

        Set<Constraint> base = new BWConsts(v).getConstraints();
        Set<Constraint> reg = new RegularConsts(v).getConstraints();
        Set<Constraint> inc = new IncreasingConsts(v).getConstraints();
        Set<Constraint> onePile = new OnePileConsts(v).getConstraints();
        Set<Constraint> alt = new AlternatingConsts(v).getConstraints();

        // chaque configuration est une liste de piles (du bas vers le haut)
        List<List<Integer>> config1 = Arrays.asList(
            Arrays.asList(0, 1, 2),
            Arrays.asList(3, 4),
            Arrays.asList(5)
        );

        List<List<Integer>> config2 = Arrays.asList(
            Arrays.asList(3, 1),
            Arrays.asList(0),
            Arrays.asList(2, 4, 5)
        );

        List<List<Integer>> config3 = Arrays.asList(
            Arrays.asList(0, 1, 3),
            Arrays.asList(2),
            Arrays.asList(4, 5)
        );

        List<List<Integer>> config4 = Arrays.asList(
            Arrays.asList(5, 3, 1),
            Arrays.asList(0, 2, 4),
            new ArrayList<Integer>()      // pile vide
        );

        // une seule pile, croissante
        List<List<Integer>> config5 = Arrays.asList(
            Arrays.asList(0, 1, 2, 3, 4, 5),
            new ArrayList<Integer>(),
            new ArrayList<Integer>()
        );

        // pile vide au milieu : alternée
        List<List<Integer>> config6 = Arrays.asList(
            Arrays.asList(0, 1, 2),
            new ArrayList<Integer>(),
            Arrays.asList(3, 4, 5)
        );

        tester(v, "config1", config1, base, reg, inc, onePile, alt);
        tester(v, "config2", config2, base, reg, inc, onePile, alt);
        tester(v, "config3", config3, base, reg, inc, onePile, alt);
        tester(v, "config4", config4, base, reg, inc, onePile, alt);
        tester(v, "config5", config5, base, reg, inc, onePile, alt);
        tester(v, "config6", config6, base, reg, inc, onePile, alt);
    }
}