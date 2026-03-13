package M;


/**
 * Classe che rappresenta un power-up di tipo Bomba Counter nel gioco.
 */
public class BombaCounterPU extends AbstractPowerup {
    private int bombaCount; // Contatore delle bombe

    /**
     * Costruttore della classe BombaCounterPU.
     *
     * @param rowIndex Indice della riga in cui posizionare il power-up
     * @param colIndex Indice della colonna in cui posizionare il power-up
     */
    public BombaCounterPU(int rowIndex, int colIndex) {
        super(colIndex, rowIndex); // Chiama il costruttore della classe madre AbstractPowerup
    }

    /**
     * Restituisce il numero di bombe aggiunte o incrementate dal power-up.
     *
     * @return Numero di bombe aggiunte o incrementate dal power-up
     */
    public int getBombaCount() {
        return bombaCount;
    }

    /**
     * Override del metodo astratto getEffectType della classe madre AbstractPowerup.
     * Restituisce il tipo di effetto del power-up, in questo caso "BombCounter".
     *
     * @return Tipo di effetto del power-up, "BombCounter"
     */
    @Override
    public String getEffectType() {
        return "BombCounter";
    }
}

