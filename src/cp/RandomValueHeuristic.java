package cp;

import modelling.Variable;
import java.util.*;

/**
 * Mélanger les valeurs aléatoirement avant de les essayer.
 *
 * @author Moali & Talamalek
 */
public class RandomValueHeuristic implements ValueHeuristic {

    private Random random;

    /**
     * Construit une heuristique de valeur aléatoire.
     *
     * @param random le générateur aléatoire utilisé pour mélanger les valeurs
     */
    public RandomValueHeuristic(Random random) {
        this.random = random;
    }

    /**
     * Retourne les valeurs du domaine mélangées (pseudo-)uniformément.
     *
     * @param variable la variable dont on ordonne les valeurs
     * @param domain   l'ensemble des valeurs du domaine
     * @return une liste contenant les valeurs du domaine dans un ordre aléatoire
     */
    @Override
    public List<Object> ordering(Variable variable, Set<Object> domain) {
        // Copie le domaine dans une liste (car un Set n'a pas d'ordre).
        List<Object> list = new ArrayList<>(domain);
        // Mélange la liste en utilisant le Random fourni.
        Collections.shuffle(list, random);
        return list;
    }
}