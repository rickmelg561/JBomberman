package M;

/**
 * Modello che rappresenta le statistiche relative alle vittorie e alle partite giocate.
 * 
 * Questa classe tiene traccia del numero di vittorie e del numero totale di partite giocate.
 */
public class VittoriaModel {
    private int numeroVittorie;
    private int partiteGiocate;

    /**
     * Costruttore di default per inizializzare un nuovo modello di vittoria.
     * Inizializza il numero di vittorie a 0 e il numero di partite giocate a 0.
     */
    public VittoriaModel() {
        numeroVittorie = 0;
        this.partiteGiocate = 0;
    }
    
    /**
     * Incrementa il contatore delle vittorie.
     * Incrementa di uno il numero di vittorie.
     */
    public void incrementaVittorie() {
        numeroVittorie++;
    }
    
    /**
     * Incrementa il contatore delle partite giocate.
     * Incrementa di uno il numero di partite giocate.
     */
    public void incrementaPartiteGiocate() {
        this.partiteGiocate++;
    }
    
    /**
     * Restituisce il numero di vittorie registrate.
     * 
     * @return Il numero di vittorie.
     */
    public int getNumeroVittorie() {
        return numeroVittorie;
    }
    
    /**
     * Restituisce il numero totale di partite giocate.
     * 
     * @return Il numero di partite giocate.
     */
    public int getPartiteGiocate() {
        return partiteGiocate;
    }
}

