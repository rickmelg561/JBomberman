package M;

/**
 * Enumerazione che rappresenta diversi tipi di avatar disponibili nel gioco.
 */
public enum Avatar {
    
    GIOCATORE("GIOCATORE"), // Avatar del giocatore principale
    BLU("BLU"),             // Avatar di colore blu
    NERO("NERO"),           // Avatar di colore nero
    ARANCIONE("ARANCIONE"); // Avatar di colore arancione

    private final String stringValue; // Valore stringa associato all'avatar

    /**
     * Costruttore dell'enum Avatar.
     *
     * @param stringValue Il valore stringa associato all'avatar
     */
    Avatar(String stringValue) {
        this.stringValue = stringValue;
    }

    /**
     * Restituisce il valore stringa dell'avatar.
     *
     * @return Il valore stringa dell'avatar
     */
    public String getStringValue() {
        return stringValue;
    }

    /**
     * Converte una stringa nel corrispondente valore dell'enum Avatar.
     * Se la stringa non corrisponde a nessun valore dell'enum, restituisce l'avatar di default "GIOCATORE".
     *
     * @param stringValue La stringa da convertire in un valore dell'enum Avatar
     * @return L'avatar corrispondente alla stringa fornita, o l'avatar di default se non riconosciuto
     */
    public static Avatar fromString(String stringValue) {
        for (Avatar avatar : Avatar.values()) {
            if (avatar.stringValue.equals(stringValue)) {
                return avatar;
            }
        }
        System.err.println("Avatar non riconosciuto: " + stringValue);
        return Avatar.GIOCATORE; // Ritorna l'avatar di default se non riconosciuto
    }
}
