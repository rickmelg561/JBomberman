package M;

/**
 * Rappresenta un power-up di invincibilità che può essere raccolto nel gioco.
 */
public class InvincibilityPowerup extends AbstractPowerup {
    private int invincibility; // Durata dell'invincibilità

    /**
     * Costruttore per creare un power-up di invincibilità con la posizione specificata e la durata.
     *
     * @param rowIndex     Indice della riga della posizione del power-up
     * @param colIndex     Indice della colonna della posizione del power-up
     * @param invincibility Durata dell'invincibilità associata al power-up
     */
    public InvincibilityPowerup(int rowIndex, int colIndex, int invincibility) {
        super(colIndex, rowIndex); // Chiama il costruttore della superclasse AbstractPowerup
        this.invincibility = invincibility;
    }

    /**
     * Restituisce la durata dell'invincibilità associata a questo power-up.
     *
     * @return Durata dell'invincibilità
     */
    public int getInvincibility() {
        return invincibility;
    }

    @Override
    public String getEffectType() {
        return "Invincibility"; // Tipo di effetto del power-up
    }
}
