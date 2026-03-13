package C;

import java.awt.Graphics2D;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.KeyStroke;

import C.AbstractPersonaggio.Movimenti;
import M.Bomba;
import M.GameStats;
import V.Componenti;
import M.Avatar;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.KeyStroke;

/**
 * La classe Giocatore rappresenta un personaggio giocabile nel gioco, 
 * estendendo la classe AbstractPersonaggio e aggiungendo funzionalità specifiche del giocatore.
 */
public class Giocatore extends AbstractPersonaggio {

    private final static int PLAYER_START_X = 60;
    private final static int PLAYER_START_Y = 60;
    private final static int PLAYER_PIXELS_BY_STEP = 8;
    private static String avatar;
    private int raggioEsplosione;
    private int bombCount;
    private Pavimento pavimento;
    private Avatar selectedAvatar;
    private Componenti componenti;
    private GameStats gameStats;
    private boolean invincible;

    /**
     * Azione per il movimento verso l'alto.
     */
    public Action su = new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            Mosse(Movimenti.SU);
        }
    };

    /**
     * Azione per il movimento verso destra.
     */
    public Action destra = new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            Mosse(Movimenti.DX);
        }
    };

    /**
     * Azione per il movimento verso il basso.
     */
    public Action giu = new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            Mosse(Movimenti.GIU);
        }
    };

    /**
     * Azione per il movimento verso sinistra.
     */
    public Action sinistra = new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            Mosse(Movimenti.SX);
        }
    };

    /**
     * Azione per piazzare una bomba.
     */
    public Action Bomba = new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            if (!pavimento.casellaConBomba(getRowIndex(), getColIndex()) && pavimento.getBombListSize() < getBombCount()) {
                pavimento.addBombaList(new Bomba(getRowIndex(), getColIndex(), getRaggioEsplosione()));
            }
            pavimento.notifyListeners();
        }
    };

    /**
     * Costruttore della classe Giocatore.
     *
     * @param componenti i componenti del gioco
     * @param pavimento il pavimento del gioco
     */
    public Giocatore(Componenti componenti, Pavimento pavimento) {
        super(PLAYER_START_X, PLAYER_START_Y, PLAYER_PIXELS_BY_STEP);
        raggioEsplosione = 1;
        bombCount = 1;
        this.pavimento = pavimento;
        setButtons(componenti);

        gameStats = GameStats.getGameStats("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\datiPartita\\dati_partita.json");
        avatar = gameStats.getAvatar();
        System.out.println("Avatar impostato: " + avatar);
        componenti.setDisegno(avatar);
    }

    /**
     * Imposta i tasti della tastiera per i movimenti e le azioni del giocatore.
     *
     * @param componenti i componenti del gioco
     */
    public void setButtons(Componenti componenti) {
        componenti.getInputMap().put(KeyStroke.getKeyStroke("RIGHT"), "moveDx");
        componenti.getInputMap().put(KeyStroke.getKeyStroke("LEFT"), "moveSx");
        componenti.getInputMap().put(KeyStroke.getKeyStroke("UP"), "moveSu");
        componenti.getInputMap().put(KeyStroke.getKeyStroke("DOWN"), "moveGiu");
        componenti.getInputMap().put(KeyStroke.getKeyStroke("SPACE"), "Bomba");
        componenti.getActionMap().put("moveDx", destra);
        componenti.getActionMap().put("moveSx", sinistra);
        componenti.getActionMap().put("moveSu", su);
        componenti.getActionMap().put("moveGiu", giu);
        componenti.getActionMap().put("Bomba", Bomba);
    }

    /**
     * Restituisce il numero di bombe disponibili.
     *
     * @return il numero di bombe
     */
    public int getBombCount() {
        return bombCount;
    }

    /**
     * Imposta il numero di bombe disponibili.
     *
     * @param bombCount il numero di bombe
     */
    public void setBombCount(int bombCount) {
        this.bombCount = bombCount;
    }

    /**
     * Restituisce il raggio dell'esplosione della bomba.
     *
     * @return il raggio dell'esplosione
     */
    public int getRaggioEsplosione() {
        return raggioEsplosione;
    }

    /**
     * Imposta il raggio dell'esplosione della bomba.
     *
     * @param raggioEsplosione il raggio dell'esplosione
     */
    public void setRaggioEsplosione(int raggioEsplosione) {
        this.raggioEsplosione = raggioEsplosione;
    }

    /**
     * Restituisce lo stato di invincibilità del giocatore.
     *
     * @return true se il giocatore è invincibile, altrimenti false
     */
    public boolean isInvincible() {
        return invincible;
    }

    /**
     * Imposta lo stato di invincibilità del giocatore.
     *
     * @param invincible lo stato di invincibilità
     */
    public void setInvincible(boolean invincible) {
        this.invincible = invincible;
    }

    /**
     * Gestisce il movimento del giocatore e controlla le collisioni con gli oggetti nel gioco.
     *
     * @param movimenti il movimento da eseguire
     */
    private void Mosse(Movimenti movimenti) {
        movimenti(movimenti);
        if (pavimento.collisionConBlocco(this)) {
            MovimentiBack(movimenti);
        }
        if (pavimento.collisionConBombe(this)) {
            MovimentiBack(movimenti);
        }
        if (pavimento.collisionConNemici()) {
            pavimento.setIsFine(true);
        }

        pavimento.checkPlayerEsploso();
        pavimento.collisionWithPowerup();
        pavimento.notifyListeners();
    }
}
