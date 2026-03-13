package M;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.JFrame;
import javax.swing.Timer;

import C.GameOverController;
import C.MenuController;
import C.Pavimento;
import C.VittoriaController;
import V.BomberView;
import V.GameOverView;
import V.MenuView;
import V.ScorePanel;
import V.VittoriaView;

/**
 * Classe principale per il gioco JBomberMan.
 * Gestisce l'avvio del gioco, la gestione del timer e i vari stati di vittoria e sconfitta.
 */
public class JBomberMan {

    private static final int TIME_STEP = 30; // Intervallo di tempo per il timer in millisecondi
    private static int width = 10; // Larghezza del pavimento di gioco
    private static int height = 10; // Altezza del pavimento di gioco
    private static int numNemici = 6; // Numero di nemici presenti nel gioco
    private static Timer clockTimer = null; // Timer per gestire l'aggiornamento del gioco
    private static AudioManager audioManager = AudioManager.getInstance(); // Gestore audio per il gioco
    private static GameStats gameStats = new GameStats(); // Statistiche di gioco
    private static VittoriaModel vittoriaModel = new VittoriaModel(); // Modello per la schermata di vittoria
    private static GameOverModel gameOverModel = new GameOverModel(); // Modello per la schermata di game over

    /**
     * Costruttore di default per la classe JBomberMan.
     */
    public JBomberMan() {}

    /**
     * Metodo principale per avviare il gioco.
     * Crea il modello, la vista e il controller per il menu principale.
     *
     * @param args Argomenti da linea di comando (non utilizzati)
     */
    public static void main(String[] args) {
        MenuModel menuModel = new MenuModel();
        MenuView menuView = new MenuView();
        MenuController menuController = new MenuController(menuModel, menuView);
    }

    /**
     * Avvia il gioco inizializzando il pavimento di gioco, il pannello punteggio, la vista del gioco,
     * e avvia il timer per l'aggiornamento del gioco.
     */
    public static void startGame() {
        audioManager.playMusic("That's it for today (LOOP).wav"); // Avvia la musica di sottofondo

        Pavimento pavimento = new Pavimento(width, height, numNemici); // Crea il pavimento di gioco
        ScorePanel scorePanel = new ScorePanel(); // Crea il pannello dei punteggi
        BomberView frame = new BomberView("Bomberman", pavimento, scorePanel); // Crea la vista principale del gioco

        frame.setLocationRelativeTo(null); // Imposta la posizione della finestra al centro dello schermo
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Chiude l'applicazione quando si chiude la finestra
        pavimento.addFloorListener(frame.getComponenti()); // Aggiunge i listener per il pavimento

        // Azione da eseguire ad ogni tick del timer
        Action doOneStep = new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                tick(frame, pavimento); // Esegue un tick del gioco
            }
        };

        clockTimer = new Timer(TIME_STEP, doOneStep); // Crea il timer con l'azione definita
        clockTimer.setCoalesce(true); // Assicura che il timer si comporti correttamente se il sistema è occupato
        clockTimer.start(); // Avvia il timer
    }

    /**
     * Metodo chiamato ad ogni tick del timer.
     * Gestisce i vari stati di gioco (vittoria, sconfitta, movimento nemici, countdown bombe, esplosioni).
     *
     * @param frame     Vista principale del gioco
     * @param pavimento Pavimento di gioco
     */
    private static void tick(BomberView frame, Pavimento pavimento) {
        if (pavimento.getIsFine()) {
            gameOver(frame, pavimento); // Se la partita è finita con sconfitta, gestisce il game over
        } else if (pavimento.isVittoria()) {
            frame.dispose(); // Chiude la vista principale del gioco
            vittoria(frame, pavimento); // Se la partita è finita con vittoria, gestisce la vittoria
        } else {
            pavimento.moveNemici(); // Muove i nemici
            pavimento.bombCountdown(); // Avvia il countdown delle bombe
            pavimento.gestioneEsplosione(); // Gestisce le esplosioni delle bombe
            pavimento.personaggioEsploso(); // Gestisce lo stato di esplosione del personaggio
            pavimento.notifyListeners(); // Notifica gli eventi ai listener registrati
        }
    }

    /**
     * Gestisce lo stato di vittoria del gioco.
     * Ferma il timer, chiude la vista principale, aggiorna le statistiche di gioco e visualizza la schermata di vittoria.
     *
     * @param frame     Vista principale del gioco
     * @param pavimento Pavimento di gioco
     */
    private static void vittoria(BomberView frame, Pavimento pavimento) {
        clockTimer.stop(); // Ferma il timer
        frame.dispose(); // Chiude la vista principale del gioco

        gameStats.incrementaVittorie(); // Incrementa le vittorie nelle statistiche di gioco

        VittoriaView vittoriaView = new VittoriaView(); // Crea la vista di vittoria
        System.out.println("Numero di vittorie: " + gameStats.getVittorie());
        System.out.println("Numero di partite giocate: " + gameStats.getPartitaGiocata());
        VittoriaController vittoriaController = new VittoriaController(vittoriaModel, vittoriaView); // Crea il controller di vittoria
        gameStats.saveToJson("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\datiPartita\\dati_partita.json"); // Salva le statistiche su file JSON
    }

    /**
     * Gestisce lo stato di game over del gioco.
     * Ferma il timer, chiude la vista principale, aggiorna le statistiche di gioco e visualizza la schermata di game over.
     *
     * @param frame     Vista principale del gioco
     * @param pavimento Pavimento di gioco
     */
    private static void gameOver(BomberView frame, Pavimento pavimento) {
        clockTimer.stop(); // Ferma il timer
        frame.dispose(); // Chiude la vista principale del gioco

        gameStats.incrementaSconfitte(); // Incrementa le sconfitte nelle statistiche di gioco

        GameOverView gameOverView = new GameOverView(); // Crea la vista di game over
        System.out.println("Numero di sconfitte: " + gameStats.getSconfitte());
        System.out.println("Numero di partite giocate: " + gameStats.getPartitaGiocata());
        GameOverController gameOverController = new GameOverController(gameOverModel, gameOverView); // Crea il controller di game over
        gameStats.saveToJson("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\datiPartita\\dati_partita.json"); // Salva le statistiche su file JSON
    }
}

