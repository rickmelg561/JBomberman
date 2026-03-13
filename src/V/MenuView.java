package V;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * JFrame che rappresenta la schermata del menu principale del gioco, con pulsanti per avviare una nuova partita,
 * gestire il profilo, visualizzare i crediti e uscire dal gioco.
 */
public class MenuView extends JFrame {
    private JButton nuovaPartitaButton;
    private JButton gestioneProfiloButton;
    private JButton creditsButton;
    private JButton esciButton;

    /**
     * Costruttore della classe MenuView che inizializza la finestra del menu principale.
     * Imposta il titolo della finestra, l'icona di sfondo e posiziona i pulsanti principali.
     */
    public MenuView() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 640);
        setTitle("Menu");

        // Caricamento e scalatura dell'immagine di sfondo
        ImageIcon backgroundIcon = new ImageIcon("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Schermata\\background6.png");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(800, 640, Image.SCALE_SMOOTH);
        backgroundIcon = new ImageIcon(backgroundImage);
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, 800, 640);

        // Creazione del pannello trasparente
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(null);

        // Creazione dei pulsanti principali e impostazione delle dimensioni e posizioni
        nuovaPartitaButton = new JButton("Nuova Partita");
        gestioneProfiloButton = new JButton("Gestione Profilo");
        esciButton = new JButton("Esci");

        Dimension buttonSize = new Dimension(150, 40);
        nuovaPartitaButton.setPreferredSize(buttonSize);
        gestioneProfiloButton.setPreferredSize(buttonSize);
        esciButton.setPreferredSize(buttonSize);

        nuovaPartitaButton.setBounds(325, 150, 150, 40);
        gestioneProfiloButton.setBounds(325, 200, 150, 40);
        esciButton.setBounds(325, 250, 150, 40);

        // Aggiunta dei pulsanti al pannello principale
        panel.add(nuovaPartitaButton);
        panel.add(gestioneProfiloButton);
        panel.add(esciButton);

        // Impostazione del layout della finestra e aggiunta del pannello con sfondo
        setContentPane(backgroundLabel);
        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    /**
     * Metodo per aggiungere un listener al pulsante "Nuova Partita".
     *
     * @param listener ActionListener da associare al pulsante.
     */
    public void addNuovaPartitaListener(ActionListener listener) {
        nuovaPartitaButton.addActionListener(listener);
    }

    /**
     * Metodo per aggiungere un listener al pulsante "Gestione Profilo".
     *
     * @param listener ActionListener da associare al pulsante.
     */
    public void addGestioneProfiloListener(ActionListener listener) {
        gestioneProfiloButton.addActionListener(listener);
    }

    /**
     * Metodo per aggiungere un listener al pulsante "Esci".
     *
     * @param listener ActionListener da associare al pulsante.
     */
    public void addEsciListener(ActionListener listener) {
        esciButton.addActionListener(listener);
    }
}

