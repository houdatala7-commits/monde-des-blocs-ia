package modelling;

import java.util.Set;

/**
 * Représente une variable booléenne.
 * 
 * Une BooleanVariable est une Variable dont le domaine est
 * fixé à {true, false}.
 * 
 * L'égalité est héritée de Variable : deux BooleanVariable sont
 * égales si elles ont le meme nom.
 * 
 * @author Moali & Talamalek
 */
public class BooleanVariable extends Variable {

    /**
     * Constructeur de BooleanVariable.
     * 
     * Initialise le domaine à {true, false}.
     * 
     * @param name le nom de la variable
     */
    public BooleanVariable(String name) {
        // Appel au constructeur
        super(name, Set.of(true, false));
    }
    
    

}





























