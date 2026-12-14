package modelling;

import java.util.Set;

/**
 * Représente une variable avec un nom et un domaine de valeurs.
 * 
 * Deux variables sont considérées égales si elles ont le meme nom,
 * indépendamment de leur domaine.
 * 
 * @author MOALI & TALAMALEK
 */

public class Variable {

    protected String name;//accessible aussi dans les classes qui héritent
    protected Set<Object> domain;//l'ens de valeurs possibles vu en cours


    /**
     * Constructeur de Variable.
     * 
     * @param name le nom de la variable
     * @param domain le domaine des valeurs possibles
     */
    public Variable(String name,Set<Object> domain){
        this.name = name;
        this.domain = domain;
    }

    /**
     * Retourne le nom de la variable.
     * 
     * @return le nom
     */
    public String getName(){
        return name;
    }


    /**
     * Retourne le domaine de la variable.
     * 
     * @return le domaine (ensemble de valeurs)
     */
    public Set<Object> getDomain(){
        return domain;
    }


    /**
     * Compare cette variable à un autre objet.
     * 
     * Deux variables sont égales si elles ont le meme nom.
     * 
     * @param obj l'objet à comparer
     * @return true si les noms sont égaux, false sinon
     * 
     * @author Moali & Talamalek
     */
    @Override 
       public boolean equals(Object obj){
        if(this == obj) return true;
        // Pas une Variable -> pas égaux
        if(!(obj instanceof Variable)) return false; //instanceof verifie le type de l'obj
        Variable variable = (Variable) obj;
        return this.name.equals(variable.getName());
    }

    /**
     * Retourne le code de hachage de la variable (basé sur le nom).
     * 
     * @return le hashCode du nom
     */
    @Override
     public int hashCode() {
        return this.name.hashCode();
    }

    /**
     * Retourne une représentation textuelle de la variable.
     * 
     * @return le nom de la variable
     */
    @Override 
        public String toString(){
        return name;
    }
}