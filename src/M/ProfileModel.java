package M;

import java.util.Map;

import java.util.Map;

/**
 * Modello che rappresenta il profilo di un giocatore nel gioco.
 * 
 * Questa classe gestisce le informazioni relative al profilo del giocatore,
 * inclusi l'avatar selezionato, il nome del giocatore e le statistiche di gioco.
 */
public class ProfileModel {
    private String selectedAvatar;
    private String selectedPlayer;
    private Map<String, Integer> statistics;
    
    /**
     * Costruttore di default per inizializzare un nuovo profilo giocatore.
     * Inizializza l'avatar e il nome del giocatore come vuoti.
     */
    public ProfileModel() {
        selectedAvatar = "";
        selectedPlayer = "";
    }

    /**
     * Restituisce l'avatar attualmente selezionato per il profilo.
     * 
     * @return Il valore dell'avatar selezionato.
     */
    public String getSelectedAvatar() {
        return selectedAvatar;
    }

    /**
     * Imposta l'avatar selezionato per il profilo.
     * 
     * @param selectedAvatar Il valore dell'avatar da impostare.
     */
    public void setSelectedAvatar(String selectedAvatar) {
        this.selectedAvatar = selectedAvatar;
    }

    /**
     * Restituisce il nome del giocatore associato al profilo.
     * 
     * @return Il nome del giocatore.
     */
    public String getSelectedPlayer() {
        return selectedPlayer;
    }

    /**
     * Imposta il nome del giocatore per il profilo.
     * 
     * @param selectedPlayer Il nome del giocatore da impostare.
     */
    public void setSelectedPlayer(String selectedPlayer) {
        this.selectedPlayer = selectedPlayer;
    }

    /**
     * Restituisce il valore corrente della statistica specificata per il giocatore.
     * Se la statistica non esiste, ritorna 0.
     * 
     * @param statistica La statistica di gioco di cui si vuole ottenere il valore.
     * @return Il valore della statistica specificata.
     */
    public int getStatistics(String statistica) {
        return statistics.getOrDefault(statistica, 0);
    }

    /**
     * Imposta il valore della statistica specificata per il giocatore.
     * 
     * @param statistica La statistica di gioco da impostare.
     * @param valore Il valore da assegnare alla statistica.
     */
    public void setStatistic(String statistica, int valore) {
        statistics.put(statistica, valore);
    }

    /**
     * Incrementa il contatore delle vittorie del giocatore.
     * Ottiene il valore corrente delle vittorie, incrementa di 1 e imposta il nuovo valore.
     */
    public void incrementVittoria() {
        int vittorie = getStatistics("Vittorie");
        setStatistic("Vittorie", vittorie + 1);
    }

    /**
     * Incrementa il contatore delle sconfitte del giocatore.
     * Ottiene il valore corrente delle sconfitte, incrementa di 1 e imposta il nuovo valore.
     */
    public void incrementSconfitta() {
        int sconfitte = getStatistics("Sconfitte");
        setStatistic("Sconfitte", sconfitte + 1);
    }
}

