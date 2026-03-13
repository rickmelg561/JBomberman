package M;


/**
 * Classe che rappresenta un power-up di tipo Bomba Raggio nel gioco.
 */
public class BombaRaggioPU extends AbstractPowerup {
    private int currentExplosionRadius; // Raggio corrente dell'esplosione della bomba

    /**
     * Costruttore della classe BombaRaggioPU.
     *
     * @param rowIndex Indice della riga in cui posizionare il power-up
     * @param colIndex Indice della colonna in cui posizionare il power-up
     */
    public BombaRaggioPU(int rowIndex, int colIndex) {
        super(colIndex, rowIndex); // Chiama il costruttore della classe madre AbstractPowerup
    }

    /**
     * Restituisce il raggio corrente dell'esplosione della bomba associato al power-up.
     *
     * @return Raggio corrente dell'esplosione della bomba
     */
    public int getCurrentExplosionRadius() {
        return currentExplosionRadius;
    }

    /**
     * Override del metodo astratto getEffectType della classe madre AbstractPowerup.
     * Restituisce il tipo di effetto del power-up, in questo caso "BombRadius".
     *
     * @return Tipo di effetto del power-up, "BombRadius"
     */
    @Override
    public String getEffectType() {
        return "BombRadius";
    }
}

