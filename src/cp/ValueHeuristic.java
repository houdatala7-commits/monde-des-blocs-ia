package cp;

import modelling.Variable;
import java.util.List;
import java.util.Set;

/**
 * Interface représentant une heuristique de choix de valeur.
 * 
 * On peut essayer les valeurs les plus "prometteuses" en premier, pour
 * trouver une solution plus vite et éviter d'explorer des branches inutiles.
 * 
 *
 * @author Moali & Talamalek
 */
public interface ValueHeuristic {

    /**
     * Ordonne les valeurs du domaine d'une variable selon l'heuristique.
     *
     * @param variable la variable dont on souhaite ordonner les valeurs
     * @param domain   l'ensemble des valeurs encore possibles pour cette variable
     * @return une liste contenant les valeurs du domaine, ordonnées de la plus prometteuse (en premier ) à la moins prometteuse (en dernier)
     */
    List<Object> ordering(Variable variable, Set<Object> domain);
}