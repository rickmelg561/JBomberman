package C;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

import org.json.simple.JSONObject;


import M.JBomberMan;
import M.MenuModel;
import M.ProfileModel;
import M.VittoriaModel;
import V.BomberView;
import V.MenuView;
import V.ProfileView;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import org.json.simple.JSONObject;

/**
 * La classe MenuController gestisce le azioni del menu principale del gioco.
 */
public class MenuController {
    private MenuModel model;
    private MenuView view;
    private BomberView bomberView;
    private VittoriaModel vittoriaModel;

    /**
     * Costruttore della classe MenuController.
     *
     * @param model il modello del menu
     * @param view la vista del menu
     */
    public MenuController(MenuModel model, MenuView view) {
        this.model = model;
        this.view = view;

        // Collega i listener ai rispettivi bottoni nella vista
        view.addNuovaPartitaListener(new NuovaPartitaListener());
        view.addGestioneProfiloListener(new GestioneProfiloListener());
        view.addEsciListener(new EsciListener());
    }

    /**
     * Listener per il bottone "Nuova Partita".
     */
    public class NuovaPartitaListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // evento bottone di Nuova Partita
            view.dispose();
            JBomberMan partitaBomberMan = new JBomberMan();
            partitaBomberMan.startGame();
        }
    }

    /**
     * Listener per il bottone "Gestione Profilo".
     */
    private class GestioneProfiloListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // evento bottone di Gestione Profilo
            view.dispose();
            ProfileModel model = new ProfileModel();
            ProfileView view = new ProfileView();
            ProfileController controller = new ProfileController(model, view);
        }
    }

    /**
     * Listener per il bottone "Esci".
     */
    private class EsciListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // evento bottone Esci
            resetGameStats();
            System.exit(0); // Chiude l'applicazione
        }
    }

    /**
     * Reset delle statistiche e dei dati del giocatore.
     */
    private void resetGameStats() {
        // reset delle statistiche e dati del giocatore 
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("NomeGiocatore", "");
        jsonObject.put("Avatar Impostato", "");
        jsonObject.put("partiteGiocate", 0);
        jsonObject.put("vittorie", 0);
        jsonObject.put("sconfitte", 0);

        try (FileWriter file = new FileWriter("C:\\Users\\rsmr0\\Documents\\Università\\JBomber\\datiPartita\\dati_partita.json")) {
            file.write(jsonObject.toJSONString());
            file.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
