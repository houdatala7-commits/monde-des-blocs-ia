package blocksworld;

import javax.swing.JComponent;

/**
 * Contrat d'une interface de démo (planification, CSP, fouille de données).
 *
 * BWHome ne connaît que cette interface : il appelle ces méthodes sur la
 * démo choisie, sans savoir laquelle c'est.
 *
 * @author Moali & Talamalek
 */
interface UI {

    /**
     * Retourne le composant propre à la démo (liste déroulante).
     *
     * @return le composant, ou null si la démo n'en a pas
     */
    JComponent extra();

    /**
     * Prépare l'écran : titres, texte du bouton « Calculer », message d'accueil.
     */
    void open();

    /**
     * Action du bouton « Générer ».
     */
    void generate();

    /**
     * Action du bouton « Calculer ».
     * Typiquement, lance l'algorithme (planificateur, solveur CSP, extraction de règles)
     */
    void compute();

    /**
     * Indique si le bouton « Calculer » est utilisable.
     *
     * @return true si le bouton doit être actif, false sinon
     */
    boolean canRun();
}