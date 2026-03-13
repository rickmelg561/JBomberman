package M;

/**
 * Interfaccia per gestire gli eventi di cambio nel pavimento.
 * 
 * Implementa questa interfaccia per ricevere notifiche quando avviene un cambio nel pavimento.
 */
public interface PavListener {
    /**
     * Metodo chiamato quando avviene un cambio nel pavimento.
     * 
     * Implementa questo metodo per gestire le azioni da eseguire quando il pavimento cambia.
     */
    void pavimentoCambio();
}
