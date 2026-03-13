package V;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * JFrame che rappresenta la schermata di fine gioco con un messaggio di sconfitta e un pulsante per ritornare al menu principale.
 */
public class GameOverView extends JFrame {
    private JButton returnToMenuButton;
    private JLabel sconfittaMessageLabel;

    /**
     * Costruttore della classe GameOverView che inizializza la finestra di gioco.
     * Imposta il titolo della finestra, l'icona di sfondo e posiziona i componenti grafici.
     */
    public GameOverView() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 640);
        setTitle("Game Over");

        // Caricamento e scalatura dell'immagine di sfondo
        ImageIcon backgroundIcon = new ImageIcon("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Schermata\\gameover\\gameover.jpg");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(800, 640, Image.SCALE_SMOOTH);
        backgroundIcon = new ImageIcon(backgroundImage);
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, 800, 640);

        // Creazione del pannello trasparente
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(null);

        // Creazione del pulsante per ritornare al menu principale
        Dimension buttonSize = new Dimension(150, 40);
        returnToMenuButton = new JButton("Ritorna al Menù");
        returnToMenuButton.setPreferredSize(buttonSize);
        returnToMenuButton.setBounds(300, 270, 150, 40);

        // Creazione della JLabel per visualizzare il messaggio di sconfitta
        sconfittaMessageLabel = new JLabel();
        sconfittaMessageLabel.setBounds(300, 220, 400, 40);
        sconfittaMessageLabel.setForeground(Color.WHITE);

        // Aggiunta dei componenti al pannello principale e impostazione del layout
        setContentPane(backgroundLabel);
        panel.add(sconfittaMessageLabel);
        panel.add(returnToMenuButton);
        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    /**
     * Metodo per aggiungere un listener al pulsante "Ritorna al Menù".
     *
     * @param listener ActionListener da associare al pulsante.
     */
    public void addReturnToMenuListener(ActionListener listener) {
        returnToMenuButton.addActionListener(listener);
    }

    /**
     * Metodo per aggiungere un messaggio di sconfitta da visualizzare nella schermata.
     *
     * @param message Messaggio di sconfitta da visualizzare.
     */
    public void addSconfittaMessage(String message) {
        sconfittaMessageLabel.setText(message);
    }
}
