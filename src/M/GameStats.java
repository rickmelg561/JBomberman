package M;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

/**
 * Classe per gestire le statistiche di gioco, inclusi vittorie, sconfitte, partite giocate,
 * nome del giocatore e avatar selezionato.
 */
public class GameStats {
    private int vittorie; // Contatore delle vittorie
    private int sconfitte; // Contatore delle sconfitte
    private int partitaGiocata; // Contatore delle partite giocate
    private static String nome; // Nome del giocatore
    private static Avatar avatar; // Avatar selezionato per il giocatore

    /**
     * Costruttore della classe GameStats.
     * Inizializza le statistiche di gioco a zero e imposta il nome del giocatore come vuoto.
     */
    public GameStats() {
        this.vittorie = 0;
        this.sconfitte = 0;
        this.partitaGiocata = 0;
        this.nome = "";
        this.avatar = Avatar.GIOCATORE; // Imposta l'avatar di default come GIOCATORE
    }

    /**
     * Incrementa il contatore delle vittorie e delle partite giocate.
     */
    public void incrementaVittorie() {
        vittorie++;
        partitaGiocata++;
    }

    /**
     * Incrementa il contatore delle sconfitte e delle partite giocate.
     */
    public void incrementaSconfitte() {
        sconfitte++;
        partitaGiocata++;
    }

    /**
     * Imposta il numero di vittorie.
     *
     * @param vittorie Numero di vittorie da impostare
     */
    public void setVittorie(int vittorie) {
        this.vittorie = vittorie;
    }

    /**
     * Imposta il numero di sconfitte.
     *
     * @param sconfitte Numero di sconfitte da impostare
     */
    public void setSconfitte(int sconfitte) {
        this.sconfitte = sconfitte;
    }

    /**
     * Imposta il numero di partite giocate.
     *
     * @param partitaGiocata Numero di partite giocate da impostare
     */
    public void setPartiteGiocate(int partitaGiocata) {
        this.partitaGiocata = partitaGiocata;
    }

    /**
     * Restituisce il numero di vittorie.
     *
     * @return Numero di vittorie
     */
    public int getVittorie() {
        return this.vittorie;
    }

    /**
     * Restituisce il numero di sconfitte.
     *
     * @return Numero di sconfitte
     */
    public int getSconfitte() {
        return this.sconfitte;
    }

    /**
     * Restituisce il numero di partite giocate.
     *
     * @return Numero di partite giocate
     */
    public int getPartitaGiocata() {
        return this.partitaGiocata;
    }

    /**
     * Imposta il nome del giocatore.
     *
     * @param nome Nome del giocatore da impostare
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Restituisce il nome del giocatore.
     *
     * @return Nome del giocatore
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * Imposta l'avatar del giocatore.
     *
     * @param avatar Nome dell'avatar da impostare
     */
    public void setAvatar(String avatar) {
        this.avatar = Avatar.fromString(avatar);
    }

    /**
     * Restituisce l'avatar selezionato come stringa.
     *
     * @return Nome dell'avatar selezionato
     */
    public String getAvatar() {
        return this.avatar != null ? this.avatar.getStringValue() : "";
    }

    /**
     * Salva le statistiche di gioco su un file JSON specificato.
     *
     * @param filePath Percorso del file JSON in cui salvare le statistiche
     */
    public void saveToJson(String filePath) {
        JSONObject obj = new JSONObject();
        obj.put("NomeGiocatore", this.nome);
        obj.put("avatar", this.avatar != null ? this.avatar.name() : "");
        obj.put("vittorie", this.vittorie);
        obj.put("sconfitte", this.sconfitte);
        obj.put("partiteGiocate", this.partitaGiocata);

        try (FileWriter file = new FileWriter(filePath)) {
            file.write(obj.toJSONString());
            file.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Carica le statistiche di gioco da un file JSON specificato.
     *
     * @param filePath Percorso del file JSON da cui caricare le statistiche
     * @return Oggetto GameStats contenente le statistiche caricate
     */
    public static GameStats getGameStats(String filePath) {
        GameStats gameStats = new GameStats();
        JSONParser parser = new JSONParser();
        try (FileReader reader = new FileReader(filePath)) {
            Object obj = parser.parse(reader);
            JSONObject jsonObject = (JSONObject) obj;
            gameStats.setAvatar(jsonObject.get("avatar") != null ? jsonObject.get("avatar").toString() : "");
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

