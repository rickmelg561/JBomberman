package C;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import M.AudioManager;
import M.GameOverModel;
import M.GameStats;
import M.MenuModel;
import V.GameOverView;
import V.MenuView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * La classe GameOverController gestisce la logica e l'interazione tra il modello e la vista
 * nella schermata di game over.
 */
public class GameOverController {
    private GameOverModel model;
    private GameOverView view;
    private static GameStats gameStats;
    private AudioManager audioManager;

    /**
     * Costruttore della classe GameOverController.
     *
     * @param model il modello del game over
     * @param view la vista del game over
     */
    public GameOverController(GameOverModel model, GameOverView view) {
        this.model = model;
        this.view = view;

        gameStats = GameStats.getGameStats("C:\\Users\\rsmr0\\Documents\\Università\\JBomber\\datiPartita\\dati_partita.json");
        audioManager = AudioManager.getInstance();
        
        view.addReturnToMenuListener(new ReturnToMenuListener());
        
        String sconfittaMessage = "";
        if (gameStats.getNome().isEmpty()) {
            sconfittaMessage = "Oh no hai perso, mi dispiace!";
        } else {
            sconfittaMessage = "Oh no hai perso! " + gameStats.getNome() + " mi dispiace";
        }
        view.addSconfittaMessage(sconfittaMessage);
        System.out.println(gameStats.getNome());
    }

    /**
     * Classe interna per gestire l'evento di ritorno al menù principale.
     */
    private class ReturnToMenuListener implements ActionListener {
        /**
         * Metodo chiamato quando l'azione viene eseguita.
         *
         * @param e l'evento di azione
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            if (audioManager != null) {
                audioManager.stopMusic();
            }
            view.dispose();
            MenuModel menuModel = new MenuModel();
            MenuView menuView = new MenuView();
            MenuController menuController = new MenuController(menuModel, menuView);
        }
    }
}
