package blocksworld;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.*;
import java.util.List;
import javax.swing.*;
import bwmodel.BWState;
import bwui.BWComponent;
import bwui.BWIntegerGUI;
import modelling.Variable;

/**
 * Fenêtre principale : un écran d'accueil et un écran de démo
 * partagé par les trois interfaces (PlanUI, CSPUI, MiningUI).
 *
 * @author Moali & Talamalek
 */
public class BWHome extends JFrame {

    /** Nombre de blocs. */
    static final int N = 5;

    /** Nombre de piles. */
    static final int M = 5;

    // ----- éléments partagés avec PlanUI, CSPUI et MiningUI -----

    /** Les variables du monde des blocs. */
    final BWVars vars = new BWVars(N, M);

    /** Convertisseur d'instanciation en image (BWState). */
    final BWGui conv = new BWGui(vars);

    /** Fabrique de composants graphiques de la bibliothèque bwui. */
    final BWIntegerGUI gui = new BWIntegerGUI(N);

    /** État de départ : tous les blocs dans la pile 0. */
    final Map<Variable, Object> initState;

    /** Image de gauche. */
    BWComponent<Integer> compL;

    /** Image de droite. */
    BWComponent<Integer> compR;

    /** Titre de l'image de gauche. */
    final JLabel titleL = new JLabel("", SwingConstants.CENTER);

    /** Titre de l'image de droite. */
    final JLabel titleR = new JLabel("", SwingConstants.CENTER);

    /** Zone de messages. */
    final JTextArea log = new JTextArea(9, 60);

    /** Bouton « Générer ». */
    final JButton bGen = new JButton("Générer");

    /** Bouton « Calculer ». */
    final JButton bRun = new JButton("Calculer");

    /** Bouton « Étape suivante ». */
    final JButton bNext = new JButton("Étape suivante");

    /** Images de gauche, une par étape (plan, CSP). */
    List<BWState<Integer>> frames;

    /** Images de gauche, une par règle (fouille de données). */
    List<BWState<Integer>> ruleFrames;

    /** Textes des étapes. */
    List<String> texts = new ArrayList<>();

    /** Numéro de l'étape courante. */
    int idx = 0;

    // ----- les trois interfaces -----

    /** Interface de planification. */
    private UI plan;

    /** Interface CSP. */
    private UI csp;

    /** Interface de fouille de données. */
    private UI mining;

    /** Interface actuellement affichée. */
    private UI current;

    /** Gestionnaire d'écrans (accueil / démo). */
    private CardLayout cards = new CardLayout();

    /** Panneau qui contient les deux écrans. */
    private JPanel root = new JPanel(cards);

    /**
     * Construit la fenêtre : état de départ, images, interfaces, écrans et
     * actions des boutons.
     */
    public BWHome() {
        super("Le monde des blocs");

        // état de départ : tous les blocs dans la pile 0
        List<List<Integer>> piles = new ArrayList<>();
        piles.add(Arrays.asList(0, 1, 2, 3, 4));
        for (int numero_pile = 1; numero_pile < M; numero_pile++) {
            piles.add(new ArrayList<Integer>());
        }
        initState = vars.getState(piles);

        compL = gui.getComponent(conv.makeBWState(initState));
        compR = gui.getComponent(conv.makeBWState(initState));

        plan = new PlanUI(this);
        csp = new CSPUI(this);
        mining = new MiningUI(this);

        root.add(buildHome(), "home");
        root.add(buildUI(), "UI");
        add(root);

        bGen.addActionListener(e -> generate());
        bRun.addActionListener(e -> current.compute());
        bNext.addActionListener(e -> next());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    // ---------- méthodes utilisées par les interfaces ----------

    /**
     * Ajoute un message dans la zone de messages et fait défiler jusqu'en bas.
     *
     * @param message le message à afficher
     */
    void log(String message) {
        log.append(message + "\n");
        log.setCaretPosition(log.getDocument().getLength());
    }

    /**
     * Met à jour l'état des boutons « Calculer » et « Étape suivante ».
     */
    void refresh() {
        bRun.setEnabled(current != null && current.canRun());
        bNext.setEnabled(idx < texts.size());
    }

    // ---------- écran d'accueil ----------

    /**
     * Construit l'écran d'accueil : titre, image, description de la
     * conception et boutons d'accès aux trois démos.
     *
     * @return le panneau de l'écran d'accueil
     */
    private JPanel buildHome() {
        JPanel panneau = new JPanel(new BorderLayout(10, 10));
        panneau.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titre = new JLabel("Le monde des blocs", SwingConstants.CENTER);
        titre.setFont(titre.getFont().deriveFont(28f));
        panneau.add(titre, BorderLayout.NORTH);

        JPanel centre = new JPanel(new BorderLayout(15, 0));
        centre.add(gui.getComponent(conv.makeBWState(initState)), BorderLayout.WEST);
        JLabel regles = new JLabel("<html><div style='width: 430px;'>"
        + "<b>Variables : </b><br>"
        + "on(b) : position du bloc b (un bloc ou une pile)<br>"
        + "fixed(b) : vrai si un bloc est posé sur b<br>"
        + "free(p) : vrai si la pile p est vide<br><br>"
        
        + "<b>Contraintes de base :</b><br>"
        + "Deux blocs ne sont jamais au même endroit.<br>"
        + "Si b est sur c, alors c est bloqué.<br>"
        + "Si b est dans p, alors p n'est pas libre.<br><br>"
        
        + "<b>Contraintes avancées :</b><br>"
        + "Régulière : même écart entre les blocs d'une pile.<br>"
        + "Croissante : un bloc ne va que sur un bloc plus petit.<br><br>"
        
        + "<b>Actions :</b><br>"
        + "Déplacer un bloc libre vers un autre bloc ou une pile vide (coût 1).<br><br>"
        
        + "<b>Démos :</b><br>"
        + "Planification, CSP et extraction de règles."
        + "</div></html>");
        centre.add(regles, BorderLayout.CENTER);
        panneau.add(centre, BorderLayout.CENTER);

        JButton boutonPlan = new JButton("Planning UI");
        JButton boutonCsp = new JButton("CSP UI");
        JButton boutonMining = new JButton("Mining UI");
        boutonPlan.addActionListener(e -> open(plan));
        boutonCsp.addActionListener(e -> open(csp));
        boutonMining.addActionListener(e -> open(mining));

        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton[] listeBoutons = { boutonPlan, boutonCsp, boutonMining };
        for (JButton bouton : listeBoutons) {
            bouton.setPreferredSize(new Dimension(170, 45));
            boutons.add(bouton);
        }
        panneau.add(boutons, BorderLayout.SOUTH);
        return panneau;
    }

    // ---------- écran de démo ----------

    /**
     * Construit l'écran de démo : deux images côte à côte, la barre de
     * boutons (avec les listes déroulantes des interfaces) et la zone de messages.
     *
     * @return le panneau de l'écran de démo
     */
    private JPanel buildUI() {
        JPanel panneau = new JPanel(new BorderLayout(8, 8));
        panneau.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // deux images côte à côte
        JPanel gauche = new JPanel(new BorderLayout());
        gauche.add(titleL, BorderLayout.NORTH);
        gauche.add(compL, BorderLayout.CENTER);
        JPanel droite = new JPanel(new BorderLayout());
        droite.add(titleR, BorderLayout.NORTH);
        droite.add(compR, BorderLayout.CENTER);
        JPanel etats = new JPanel(new GridLayout(1, 2, 15, 0));
        etats.add(gauche);
        etats.add(droite);
        panneau.add(etats, BorderLayout.CENTER);

        log.setEditable(false);
        log.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 12));

        // barre de boutons
        JPanel controles = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton boutonAccueil = new JButton("Accueil");
        boutonAccueil.addActionListener(e -> cards.show(root, "home"));
        controles.add(boutonAccueil);

        UI[] interfaces = { plan, csp, mining };
        for (UI interface_demo : interfaces) {
            if (interface_demo.extra() != null) {
                controles.add(interface_demo.extra());
            }
        }
        controles.add(bGen);
        controles.add(bRun);
        controles.add(bNext);

        JPanel sud = new JPanel(new BorderLayout());
        sud.add(controles, BorderLayout.NORTH);
        sud.add(new JScrollPane(log), BorderLayout.CENTER);
        panneau.add(sud, BorderLayout.SOUTH);
        return panneau;
    }

    // ---------- navigation ----------

    /**
     * Ouvre l'écran de démo pour l'interface choisie : remet tout à zéro,
     * n'affiche que la liste déroulante de cette interface, puis lui demande
     * de préparer l'écran.
     *
     * @param interface_choisie l'interface à ouvrir
     */
    private void open(UI interface_choisie) {
        current = interface_choisie;
        reinitialiser();
        log.setText("");
        compR.setState(conv.makeBWState(initState));

        // seule la liste déroulante de l'interface choisie est visible
        UI[] interfaces = { plan, csp, mining };
        for (UI interface_demo : interfaces) {
            if (interface_demo.extra() != null) {
                interface_demo.extra().setVisible(interface_demo == interface_choisie);
            }
        }

        interface_choisie.open();
        refresh();
        cards.show(root, "UI");
        pack();
    }

    /**
     * Remet à zéro les étapes et l'image de gauche.
     */
    private void reinitialiser() {
        frames = null;
        ruleFrames = null;
        texts = new ArrayList<>();
        idx = 0;
        compL.setState(conv.makeBWState(initState));
    }

    /**
     * Action du bouton « Générer » : remet à zéro puis appelle l'interface courante.
     */
    private void generate() {
        reinitialiser();
        current.generate();
        refresh();
    }

    /**
     * Action du bouton « Étape suivante » : affiche le texte de l'étape et
     * met à jour l'image de gauche (plan, CSP ou règle de fouille).
     */
    private void next() {
        if (idx >= texts.size()) {
            return;
        }
        if (frames != null) {
            log("Étape " + (idx + 1) + "/" + texts.size() + " : " + texts.get(idx));
            compL.setState(frames.get(idx + 1));
        } else {
            log(texts.get(idx));
        }
        if (ruleFrames != null && ruleFrames.get(idx) != null) {
            compL.setState(ruleFrames.get(idx));
        }
        idx++;
        if (idx == texts.size() && frames != null) {
            log("État final atteint.");
        }
        refresh();
    }

    /**
     * Point d'entrée : ouvre la fenêtre principale.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        new BWHome().setVisible(true);
    }
}