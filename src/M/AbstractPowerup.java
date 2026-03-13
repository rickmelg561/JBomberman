package M;


/**
 * Classe astratta che rappresenta un Powerup generico nel gioco. Ogni tipo specifico di Powerup
 * estenderà questa classe astratta fornendo implementazioni per il tipo di effetto del Powerup.
 */
public abstract class AbstractPowerup {
    
    private final static int POWERUP_SIZE = 30; // Dimensione standard del Powerup
    private final int x; // Coordinata X del Powerup sulla mappa
    private final int y; // Coordinata Y del Powerup sulla mappa
    private String nome = null; // Nome opzionale associato al Powerup
    
    /**
     * Costruttore per inizializzare un nuovo Powerup alle coordinate specificate.
     *
     * @param x Coordinata X del Powerup
     * @param y Coordinata Y del Powerup
     */
    public AbstractPowerup(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Metodo astratto per ottenere il tipo di effetto del Powerup.
     *
     * @return Il tipo di effetto del Powerup come stringa
     */
    public abstract String getEffectType();
    
    /**
     * Restituisce la dimensione standard del Powerup.
     *
     * @return La dimensione del Powerup in pixel
     */
    public int getPowerUpSize() {
        return POWERUP_SIZE;
    }
    
    /**
     * Ritorna la coordinata X del Powerup sulla mappa.
     *
     * @return La coordinata X del Powerup
     */
    public int getX() {
        return x;
    }
    
    /**
     * Ritorna la coordinata Y del Powerup sulla mappa.
     *
     * @return La coordinata Y del Powerup
     */
    public int getY() {
        return y;
    }
    
    /**
     * Ritorna il nome associato al Powerup, se presente.
     *
     * @return Il nome del Powerup, o null se non è stato impostato
     */
    public String getNome() {
        return nome;
    }
}
