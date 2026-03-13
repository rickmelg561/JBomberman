package M;

/**
 * Modello per gestire le statistiche di game over del gioco.
 */
public class GameOverModel {
    private int sconfitteCounter; // Contatore delle partite perse
    private int partiteGiocate; // Contatore delle partite giocate

    /**
     * Costruttore della classe GameOverModel.
     * Inizializza i contatori delle partite perse e delle partite giocate a zero.
     */
    public GameOverModel() {
        sconfitteCounter = 0;
        partiteGiocate = 0;
    }

    /**
     * Incrementa il contatore delle partite perse.
     */
    public void incrementSconfitte() {
        sconfitteCounter++;
    }

    /**
     * Incrementa il contatore delle partite giocate.
     */
    public void incrementaPartiteGiocate() {
        partiteGiocate++;
    }

    /**
     * Restituisce il numero di partite perse.
     *
     * @return Numero di partite perse
     */
    public int getSconfitte() {
        return sconfitteCounter;
    }

    /**
     * Restituisce il numero di partite giocate.
     *
     * @return Numero di partite giocate
     */
    public int getPartiteGiocate() {
        return partiteGiocate;
    }
}
