package cp;

import java.util.Map;
import modelling.Variable;

/**
 * Interface commune à tous les solveurs de contraintes du package cp.
 *
 * Chaque instance d'un solveur concret est dédiée à la résolution d'un couple
 * (variables, contraintes), fourni au constructeur. La méthode solve() exploite
 * donc les attributs de la classe plutôt que de recevoir le problème en argument.
 * 
 *
 * @author Moali & Talamalek
 */
public interface Solver {

    /**
     * Résout le problème de satisfaction de contraintes associé à ce solveur.
     *
     * @return une solution sous forme d'une affectation complète
     *         (Map associant à chaque variable une valeur), ou null si le
     *         problème n'admet aucune solution
     */
    Map<Variable, Object> solve();
}