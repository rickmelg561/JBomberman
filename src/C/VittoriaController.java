package C;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import M.AudioManager;
import M.GameStats;
import M.JBomberMan;
import M.MenuModel;
import M.VittoriaModel;
import V.BomberView;
import V.MenuView;
import V.VittoriaView;

/**
 * VittoriaController gestisce le azioni e la logica associata alla schermata di vittoria
 * nel gioco JBomberMan. Gestisce l'aggiornamento delle statistiche di gioco, la gestione
 * degli eventi dei pulsanti "Continua" e "Ritorna al Menù", e il controllo dell'audio durante
 * la visualizzazione della schermata di vittoria.
 */
public class VittoriaController {
    
    private VittoriaModel model;
    private VittoriaView view;
    private BomberView bomberView; // Da considerare se è realmente necessaria
    private static GameStats gameStats;
    private AudioManager audioManager;
    
    /**
     * Costruttore per inizializzare un nuovo VittoriaController.
     *
     * @param model Il modello di vittoria associato a questo controller
     * @param view La vista di vittoria associata a questo controller
     */
    public VittoriaController(VittoriaModel model, VittoriaView view) {
        this.model = model;
        this.view = view;
        
        // Carica le statistiche di gioco dal file JSON
        gameStats = GameStats.getGameStats("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\datiPartita\\dati_partita.json");
        audioManager = AudioManager.getInstance();
        
        // Aggiunge il listener per il pulsante "Continua"
        view.addContinueListener(new ContinueListener());
        
        // Aggiunge il listener per il pulsante "Ritorna al Menù"
        view.addReturnToMenuListener(new ReturnToMenuListener());
        
        // Costruisce il messaggio di vittoria basato sul nome del giocatore, se disponibile
        String victoryMessage = "";
        if (gameStats.getNome().isEmpty()) {
            victoryMessage = "Complimenti, sei un campione!";
        } else {
            victoryMessage = "Complimenti, " + gameStats.getNome() + ", sei un campione!";
        }
        
        // Aggiunge il messaggio di vittoria alla vista
        view.addVictoryMessage(victoryMessage);
        System.out.println(gameStats.getNome()); // Stampa il nome del giocatore a scopo di debug
    }

    /**
     * ActionListener per il pulsante "Continua", avvia un nuovo livello di gioco.
     */
    private class ContinueListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Ferma la musica di sottofondo, se presente
            if (audioManager != null) {
                audioManager.stopMusic();
            }
            
            // Chiude la vista di vittoria e avvia un nuovo livello di gioco
            view.dispose();
            JBomberMan partitaBomberMan = new JBomberMan(); // Assicurati che JBomberMan sia la classe principale del gioco
            partitaBomberMan.startGame();
        }
    }

    /**
     * ActionListener per il pulsante "Ritorna al Menù", torna al menu principale del gioco.
     */
    private class ReturnToMenuListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Ferma la musica di sottofondo, se presente
            if (audioManager != null) {
                audioManager.stopMusic();
            }
            
            // Chiude la vista di vittoria e torna al menu principale del gioco
            view.dispose();
            MenuModel menuModel = new MenuModel();
            MenuView menuView = new MenuView();
            MenuController menuController = new MenuController(menuModel, menuView);
        }
    }
    
}
