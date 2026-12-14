package blocksworld;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.*;
import javax.swing.JFrame;
import modelling.Variable;
import planning.Action;
import bwmodel.*;
import bwui.*;

/**
 * Affichage graphique du monde des blocs avec la bibliothèque bwui.
 *
 * Convertit une instanciation (Map<Variable, Object>) de variables en BWState (BWState<Integer>),
 * affiche une configuration et joue un plan pas à pas.
 *
 * @author Moali & Talamalek
 */
public class BWGui {

    /** Les variables du monde des blocs. */
    private final BWVars v;

    /**
     * Construit l'afficheur.
     *
     * @param v les variables du monde des blocs
     */
    public BWGui(BWVars v) { this.v = v; }

    /**
     * Convertit une instanciation en BWState. La bibliothèque ignore les
     * piles : seuls les blocs posés sur un autre bloc sont renseignés.
     *
     * @param inst l'instanciation des variables
     * @return l'état affichable par la bibliothèque
     */
    public BWState<Integer> makeBWState(Map<Variable, Object> inst) {
        int n = v.getNbBlocks();
        BWStateBuilder<Integer> builder = BWStateBuilder.makeBuilder(n);
        for (int b = 0; b < n; b++) {
            int under = (Integer) inst.get(v.on(b));
            if (under >= 0) builder.setOn(b, under);
        }
        return builder.getState();
    }

    /**
     * Donne à la fenêtre 60 % de la taille de l'écran et la centre.
     * setSize doit venir avant setLocationRelativeTo, sinon la fenêtre est
     * centrée avec son ancienne taille.
     *
     * @param frame la fenêtre à dimensionner
     */
    private void sizeAndCenter(JFrame frame) {
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();// on recupere les dimensions de l'ecran 
        frame.setSize((int) (screen.width * 0.6), (int) (screen.height * 0.6));
        frame.setLocationRelativeTo(null);// centre la fenetre
    }

    /**
     * Affiche une configuration dans une fenêtre.
     *
     * @param title le titre de la fenêtre
     * @param inst l'instanciation à afficher
     */
    public void show(String title, Map<Variable, Object> inst) {
        BWIntegerGUI gui = new BWIntegerGUI(v.getNbBlocks());
        JFrame frame = new JFrame(title);
        frame.add(gui.getComponent(makeBWState(inst)));
        sizeAndCenter(frame);
        frame.setVisible(true);
    }

    /**
     * Joue un plan pas à pas (une action par seconde).
     *
     * @param title le titre de la fenêtre
     * @param init l'état de départ
     * @param plan la liste des actions à jouer
     */
    public void play(String title, Map<Variable, Object> init, List<Action> plan) {
        BWIntegerGUI gui = new BWIntegerGUI(v.getNbBlocks());
        JFrame frame = new JFrame(title);
        BWComponent<Integer> component = gui.getComponent(makeBWState(init));
        frame.add(component);
        sizeAndCenter(frame);
        frame.setVisible(true);

        Map<Variable, Object> state = init;
        for (Action a : plan) {
            try { Thread.sleep(1_000); }
            catch (InterruptedException e) { e.printStackTrace(); }
            state = a.successor(state);
            component.setState(makeBWState(state));
        }
        System.out.println("Simulation of plan: done.");
    }
}