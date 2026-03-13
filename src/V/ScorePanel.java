package V;

import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.Dimension;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
/**
 * JPanel che rappresenta il pannello dei punteggi nel gioco.
 * Mostra il tempo trascorso e altre informazioni relative al gioco.
 */
public class ScorePanel extends JPanel {
    private JLabel timeLabel;
    private JLabel bombsLabel;
    private JLabel bombRangeLabel;

    private Timer timer;
    private int timeSeconds;

    /**
     * Costruttore della classe ScorePanel.
     * Configura il layout del pannello e inizializza l'etichetta del tempo.
     * Avvia un timer per aggiornare periodicamente l'etichetta del tempo.
     */
    public ScorePanel() {
        this.setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        timeLabel = new JLabel("Time: 00:00");

        this.add(Box.createRigidArea(new Dimension(10, 0)));
        this.add(timeLabel);
        this.add(Box.createRigidArea(new Dimension(10, 0)));
        this.setVisible(true);

        timeSeconds = 0;
        long delay = 0; // Partenza immediata
        long period = 1000; // Ripeti ogni secondo (1000 millisecondi)
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                // Incremento del tempo e aggiornamento dell'etichetta del tempo
                timeSeconds++;
                updateTimeLabel();
            }
        }, delay, period);
    }

    /**
     * Metodo privato per aggiornare l'etichetta del tempo.
     * Converte i secondi trascorsi in formato "minuti:secondi" e aggiorna l'etichetta corrispondente.
     */
    private void updateTimeLabel() {
        int minutes = timeSeconds / 60;
        int seconds = timeSeconds % 60;
        timeLabel.setText(String.format("Time: %02d:%02d", minutes, seconds));
    }
}
