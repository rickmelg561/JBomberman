package M;

/**
 * Classe che rappresenta una bomba nel gioco.
 */
public class Bomba {
    private final static int BOMBSIZE = 30; // Dimensione della bomba
    private final static int STARTCOUNTDOWN = 100; // Conto alla rovescia iniziale
    private int tempoEsplosione = STARTCOUNTDOWN; // Tempo rimanente prima dell'esplosione
    private final int rowIndex; // Indice della riga in cui è posizionata la bomba
    private final int colIndex; // Indice della colonna in cui è posizionata la bomba
    private int raggioEsplosione; // Raggio dell'esplosione della bomba
    private boolean fine; // Indica se la bomba ha causato la fine del gioco

    /**
     * Costruttore della classe Bomba.
     *
     * @param rowIndex Indice della riga in cui posizionare la bomba
     * @param colIndex Indice della colonna in cui posizionare la bomba
     * @param raggioEsplosione Raggio dell'esplosione della bomba
     */
    public Bomba(final int rowIndex, final int colIndex, int raggioEsplosione) {
        this.rowIndex = rowIndex;
        this.colIndex = colIndex;
        this.raggioEsplosione = raggioEsplosione;
        fine = false;
    }

    /**
     * Restituisce l'indice della riga in cui è posizionata la bomba.
     *
     * @return Indice della riga della bomba
     */
    public int getRowIndex() {
        return rowIndex;
    }

    /**
     * Restituisce l'indice della colonna in cui è posizionata la bomba.
     *
     * @return Indice della colonna della bomba
     */
    public int getColIndex() {
        return colIndex;
    }

    /**
     * Restituisce le dimensioni della bomba.
     *
     * @return Dimensioni della bomba
     */
    public static int getBOMBSIZE() {
        return BOMBSIZE;
    }

    /**
     * Restituisce il tempo rimanente prima dell'esplosione della bomba.
     *
     * @return Tempo rimanente prima dell'esplosione
     */
    public int getTempoEsplosione() {
        return tempoEsplosione;
    }

    /**
     * Imposta il tempo rimanente prima dell'esplosione della bomba.
     *
     * @param tempoEsplosione Il tempo rimanente prima dell'esplosione da impostare
     */
    public void setTempoEsplosione(final int tempoEsplosione) {
        this.tempoEsplosione = tempoEsplosione;
    }

    /**
     * Restituisce il raggio dell'esplosione della bomba.
     *
     * @return Raggio dell'esplosione della bomba
     */
    public int getExplosionRadius() {
        return raggioEsplosione;
    }

    /**
     * Verifica se la bomba ha causato la fine del gioco.
     *
     * @return true se la bomba ha causato la fine del gioco, false altrimenti
     */
    public boolean isSconfitta() {
        return fine;
    }

    /**
     * Imposta se la bomba ha causato la fine del gioco.
     *
     * @param fine true se la bomba ha causato la fine del gioco, false altrimenti
     */
    public void setSconfitta(final boolean fine) {
        this.fine = fine;
    }
}
