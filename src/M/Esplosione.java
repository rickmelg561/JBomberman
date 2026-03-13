package M;

/**
 * Classe che rappresenta un'esplosione nel gioco.
 */
public class Esplosione {
    private int rowIndex; // Indice della riga dell'esplosione
    private int colIndex; // Indice della colonna dell'esplosione
    private int durata = 5; // Durata dell'esplosione in unità di tempo

    /**
     * Costruttore della classe Esplosione.
     *
     * @param rowIndex Indice della riga in cui si verifica l'esplosione
     * @param colIndex Indice della colonna in cui si verifica l'esplosione
     */
    public Esplosione(int rowIndex, int colIndex) {
        this.rowIndex = rowIndex;
        this.colIndex = colIndex;
    }

    /**
     * Restituisce l'indice della riga in cui si verifica l'esplosione.
     *
     * @return Indice della riga dell'esplosione
     */
    public int getRowIndex() {
        return rowIndex;
    }

    /**
     * Restituisce l'indice della colonna in cui si verifica l'esplosione.
     *
     * @return Indice della colonna dell'esplosione
     */
    public int getColIndex() {
        return colIndex;
    }

    /**
     * Restituisce la durata rimanente dell'esplosione in unità di tempo.
     *
     * @return Durata rimanente dell'esplosione
     */
    public int getDurata() {
        return durata;
    }

    /**
     * Imposta la durata dell'esplosione in unità di tempo.
     *
     * @param durata Nuova durata dell'esplosione da impostare
     */
    public void setDurata(final int durata) {
        this.durata = durata;
    }
}

