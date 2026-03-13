package V;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionListener;

import javax.swing.*;

/**
 * JFrame che rappresenta la finestra di visualizzazione della vittoria nel gioco.
 * Mostra un messaggio di vittoria e fornisce opzioni per continuare o tornare al menu principale.
 */
public class VittoriaView extends JFrame {
    private JButton continueButton;
    private JButton returnToMenuButton;
    private JLabel victoryMessageLabel;
    
    /**
     * Costruttore della classe VittoriaView.
     * Configura la finestra di visualizzazione della vittoria, impostando sfondo, dimensioni e titolo.
     * Aggiunge pulsanti per continuare e tornare al menu, oltre a un'etichetta per il messaggio di vittoria.
     */
    public VittoriaView() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 640);
        setTitle("Vittoria");
        
        ImageIcon backgroundIcon = new ImageIcon("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Schermata\\vittoria\\vittoria.jpg");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(800, 640, Image.SCALE_SMOOTH);
        backgroundIcon = new ImageIcon(backgroundImage);
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, 800, 640);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(null);
        
        Dimension buttonSize = new Dimension(150, 40);
        continueButton = new JButton("Continua");
        returnToMenuButton = new JButton("Ritorna al Menù");
        
        continueButton.setBounds(325, 150, 150, 40);
        returnToMenuButton.setBounds(325, 200, 150, 40);
        
        victoryMessageLabel = new JLabel(); 
        victoryMessageLabel.setBounds(300, 100, 400, 40); 
        
        setContentPane(backgroundLabel);
        buttonPanel.add(victoryMessageLabel);
        buttonPanel.add(continueButton);
        buttonPanel.add(returnToMenuButton);
        setLayout(new BorderLayout());
        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    /**
     * Metodo per aggiungere un listener al pulsante "Continua".
     * @param listener ActionListener da associare al pulsante "Continua".
     */
    public void addContinueListener(ActionListener listener) {
        continueButton.addActionListener(listener);
    }

    /**
     * Metodo per aggiungere un listener al pulsante "Ritorna al Menù".
     * @param listener ActionListener da associare al pulsante "Ritorna al Menù".
     */
    public void addReturnToMenuListener(ActionListener listener) {
        returnToMenuButton.addActionListener(listener);
    }
    
    /**
     * Metodo per aggiungere un messaggio di vittoria da visualizzare.
     * @param message Messaggio di vittoria da mostrare nella finestra.
     */
    public void addVictoryMessage(String message) {
        victoryMessageLabel.setText(message); 
    }
}
