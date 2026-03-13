package C;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import M.Avatar;
import M.GameStats;
import M.MenuModel;
import M.ProfileModel;
import V.MenuView;
import V.ProfileView;

/**
 * ProfileController gestisce le interazioni tra il modello di profilo {@link ProfileModel},
 * la vista di profilo {@link ProfileView} e le statistiche di gioco {@link GameStats}.
 * Gestisce le azioni utente come la selezione dell'avatar, la scelta del nome del giocatore,
 * il salvataggio delle statistiche di gioco e il ritorno al menu principale.
 */
public class ProfileController {
    
    private ProfileModel model;
    private ProfileView view;
    private GameStats gameStats = new GameStats();
    
    /**
     * Costruttore per inizializzare un nuovo ProfileController.
     *
     * @param model Il modello di profilo associato a questo controller
     * @param view La vista di profilo associata a questo controller
     */
    public ProfileController(ProfileModel model, ProfileView view) {
        this.model = model;
        this.view = view;
        
        // ActionListener per il pulsante "Seleziona Avatar"
        this.view.getSelectAvatarButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mostra il pannello per la selezione dell'avatar
                view.showAvatarPanel();
            }
        });
        
        // ActionListener per il pulsante "Elenco Avatar"
        this.view.getAvatarBoxButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Ottiene l'avatar selezionato dalla vista e lo salva
                String avatar = view.getSelectedAvatar();
                gameStats.setAvatar(avatar);
                gameStats.saveToJson("C:\\Users\\rsmr0\\Documents\\Università\\JBomber\\datiPartita\\dati_partita.json");
                System.out.println("Avatar salvato: " + avatar);
            }
        });

        // ActionListener per il pulsante "Seleziona Giocatore"
        this.view.getSelectPlayerButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mostra il pannello per la scelta del nome del giocatore
                view.showNamePanel();
            }
        });

        // ActionListener per il pulsante "Salva Nome"
        this.view.getsaveNameButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Salva il nome del giocatore e aggiorna le statistiche di gioco
                String nome = view.getPlayerName();
                gameStats.setNome(nome);
                gameStats.saveToJson("C:\\Users\\rsmr0\\Documents\\Università\\JBomber\\datiPartita\\dati_partita.json");
                System.out.println("Nome salvato: " + nome);
                view.closeNamePanel();
            }
        });
        
        // ActionListener per il pulsante "Statistiche"
        this.view.getStatisticsButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Carica e visualizza le statistiche di gioco
                gameStats = getGameStats();
                view.updateStatistics(gameStats.getVittorie(), gameStats.getSconfitte(), gameStats.getPartitaGiocata());
            }
        });
        
        // ActionListener per il pulsante "Menu"
        this.view.getMenuButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Torna al menu principale chiudendo la vista corrente
                view.dispose();
                MenuModel menuModel = new MenuModel();
                MenuView menuView = new MenuView();
                MenuController menuController = new MenuController(menuModel, menuView);
            }
        });
    }
    
    /**
     * Ottiene le statistiche di gioco salvate nel file JSON.
     *
     * @return Oggetto GameStats contenente le statistiche di gioco caricate
     */
    private GameStats getGameStats() {
        JSONParser parser = new JSONParser();
        try (FileReader reader = new FileReader("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\datiPartita\\dati_partita.json")) {
            Object obj = parser.parse(reader);
            JSONObject jsonObject = (JSONObject) obj;
            gameStats.setNome(jsonObject.get("NomeGiocatore") != null ? jsonObject.get("NomeGiocatore").toString() : "");
            gameStats.setPartiteGiocate(jsonObject.get("partiteGiocate") != null ? Integer.parseInt(jsonObject.get("partiteGiocate").toString()) : 0);
            gameStats.setVittorie(jsonObject.get("vittorie") != null ? Integer.parseInt(jsonObject.get("vittorie").toString()) : 0);
            gameStats.setSconfitte(jsonObject.get("sconfitte") != null ? Integer.parseInt(jsonObject.get("sconfitte").toString()) : 0);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return gameStats;
    }
    
}

    
