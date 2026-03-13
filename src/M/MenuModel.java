package M;

import java.util.ArrayList;
import java.util.List;


/**
 * Modello per il menu del gioco che gestisce le opzioni disponibili.
 */
public class MenuModel {
    private List<String> menuOptions; // Lista delle opzioni del menu

    /**
     * Costruttore che inizializza il menu con opzioni predefinite.
     */
    public MenuModel() {
        menuOptions = new ArrayList<>();
        menuOptions.add("Nuova Partita");
        menuOptions.add("Gestione Profilo");
        menuOptions.add("Esci");
    }

    /**
     * Restituisce la lista delle opzioni nel menu.
     *
     * @return Lista delle opzioni del menu
     */
    public List<String> getMenuOptions() {
        return menuOptions;
    }

    /**
     * Aggiunge una nuova opzione al menu.
     *
     * @param option Nuova opzione da aggiungere
     */
    public void addMenuOption(String option) {
        menuOptions.add(option);
    }

    /**
     * Rimuove un'opzione esistente dal menu.
     *
     * @param option Opzione da rimuovere
     */
    public void removeMenuOption(String option) {
        menuOptions.remove(option);
    }

    /**
     * Restituisce l'opzione del menu in base all'indice specificato.
     *
     * @param index Indice dell'opzione nel menu
     * @return Opzione del menu corrispondente all'indice specificato
     * @throws IndexOutOfBoundsException Se l'indice è fuori dai limiti della lista delle opzioni
     */
    public String getMenuOption(int index) {
        if (index >= 0 && index < menuOptions.size()) {
            return menuOptions.get(index);
        } else {
            throw new IndexOutOfBoundsException("Indice non valido: " + index);
        }
    }

    /**
     * Restituisce il numero totale di opzioni nel menu.
     *
     * @return Numero di opzioni nel menu
     */
    public int getMenuSize() {
        return menuOptions.size();
    }
}