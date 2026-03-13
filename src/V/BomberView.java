package V;
import javax.swing.*;

import C.Pavimento;

import java.awt.*;
import java.awt.event.ActionEvent;

import java.awt.event.KeyEvent;

/**
 * Classe che rappresenta la finestra principale del gioco Bomberman.
 * Estende JFrame e contiene il pavimento di gioco, le componenti di gioco e il pannello degli score.
 */
public class BomberView extends JFrame {
    private Pavimento pavimento;
    private Componenti componenti;
    private ScorePanel scorePanel;

    /**
     * Costruttore per inizializzare la finestra del gioco Bomberman.
     * 
     * @param title     Il titolo della finestra.
     * @param pavimento Il pavimento di gioco da visualizzare.
     * @param scorePanel Il pannello degli score da visualizzare.
     * @throws HeadlessException Se il sistema operativo non supporta finestre.
     */
    public BomberView(final String title, Pavimento pavimento, ScorePanel scorePanel) throws HeadlessException {
        super(title);
        this.pavimento = pavimento;
        this.scorePanel = scorePanel;
        this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        componenti = new Componenti(pavimento);
        pavimento.creaGiocatore(componenti, pavimento);
        setKeyStrokes();

        this.setLayout(new BorderLayout());
        this.add(scorePanel, BorderLayout.NORTH);
        this.add(componenti, BorderLayout.CENTER);
        this.pack();
        this.setVisible(true);
    }

    /**
     * Restituisce le componenti di gioco associate alla finestra.
     * 
     * @return Le componenti di gioco.
     */
    public Componenti getComponenti() {
        return componenti;
    }

    /**
     * Restituisce il pannello degli score associato alla finestra.
     * 
     * @return Il pannello degli score.
     */
    public ScorePanel getScorePanel() {
        return scorePanel;
    }

    /**
     * Imposta la shortcut per chiudere la finestra utilizzando CTRL + W.
     */
    private void setKeyStrokes() {
        KeyStroke stroke = KeyStroke.getKeyStroke(KeyEvent.VK_W, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask());
        componenti.getInputMap().put(stroke, "q");
        componenti.getActionMap().put("q", quit);
    }

    /**
     * Azione per chiudere la finestra quando si preme CTRL + W.
     */
    private final Action quit = new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            dispose(); // Chiude la finestra corrente
        }
    };
}

