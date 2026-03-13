package C;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import javax.swing.Timer;

import C.Pavimento;
import C.AbstractPersonaggio.Movimenti;
import M.AbstractPowerup;
import M.Bomba;
import M.BombaCounterPU;
import M.BombaRaggioPU;
import M.Esplosione;
import M.InvincibilityPowerup;
import M.PavMatrice;
import M.PavListener;
import V.Componenti;

/**
 * La classe Pavimento rappresenta il campo di gioco, gestendo la disposizione dei blocchi,
 * il posizionamento di giocatori, nemici, bombe e power-up, e la gestione delle esplosioni.
 */
public class Pavimento {
    private final static double CAMBIO_PER_BREAKABLE_BLOCCO = 0.4;
    private final static double CAMBIO_RAGGIO_RAGGIO_POWERUP = 0.2;
    private final static double CAMBIO_PER_COUNTER_POWERUP = 0.5;
    private final static double CAMBIO_PER_INVICIBILITA = 0.6;
    private final PavMatrice[][] mattoni;
    private int width;
    private int height;
    private Collection<PavListener> pavListeners = new ArrayList<>();
    private Giocatore player = null;
    private Collection<Nemici> nemiciList = new ArrayList<>();
    private List<Bomba> bombaList = new ArrayList<>();
    private Collection<AbstractPowerup> powerupList = new ArrayList<>();
    private Collection<Bomba> esplosioneList = new ArrayList<>();
    private Collection<Esplosione> esplosioneCoords = new ArrayList<>();
    private boolean isFine = false;

    /**
     * Costruttore della classe Pavimento.
     *
     * @param width     la larghezza del campo di gioco
     * @param height    l'altezza del campo di gioco
     * @param numNemici il numero di nemici da spawnare
     */
    public Pavimento(int width, int height, int numNemici) {
        this.width = width;
        this.height = height;
        this.mattoni = new PavMatrice[height][width];
        powerupList = new ArrayList<>();
        BloccoBreakable();
        BloccoUnbreakable();
        spawnNemici(numNemici);
    }

    /**
     * Converte le coordinate pixel in coordinate della casella.
     *
     * @param pixelCoord la coordinata in pixel
     * @return la coordinata della casella corrispondente
     */
    public static int pixelToSquare(int pixelCoord) {
        return ((pixelCoord + Componenti.getSquareSize() - 1) / Componenti.getSquareSize()) - 1;
    }

    /**
     * Restituisce la matrice del pavimento alla posizione specificata.
     *
     * @param rowIndex l'indice della riga
     * @param colIndex l'indice della colonna
     * @return la matrice del pavimento alla posizione specificata
     */
    public PavMatrice getPavMatrice(int rowIndex, int colIndex) {
        return mattoni[rowIndex][colIndex];
    }

    /**
     * Restituisce la larghezza del pavimento.
     *
     * @return la larghezza del pavimento
     */
    public int getWidth() {
        return width;
    }

    /**
     * Restituisce l'altezza del pavimento.
     *
     * @return l'altezza del pavimento
     */
    public int getHeight() {
        return height;
    }

    /**
     * Restituisce il giocatore.
     *
     * @return il giocatore
     */
    public Giocatore getPlayer() {
        return player;
    }

    /**
     * Restituisce la lista di nemici.
     *
     * @return la lista di nemici
     */
    public Collection<Nemici> getNemiciList() {
        return nemiciList;
    }

    /**
     * Restituisce la lista di bombe.
     *
     * @return la lista di bombe
     */
    public Iterable<Bomba> getBombaList() {
        return bombaList;
    }

    /**
     * Restituisce la dimensione della lista di bombe.
     *
     * @return la dimensione della lista di bombe
     */
    public int getBombListSize() {
        return bombaList.size();
    }

    /**
     * Restituisce la lista di power-up.
     *
     * @return la lista di power-up
     */
    public Iterable<AbstractPowerup> getPowerupList() {
        return powerupList;
    }

    /**
     * Restituisce le coordinate delle esplosioni.
     *
     * @return le coordinate delle esplosioni
     */
    public Iterable<Esplosione> getEsplosioniCoords() {
        return esplosioneCoords;
    }

    /**
     * Verifica se il gioco è finito.
     *
     * @return true se il gioco è finito, false altrimenti
     */
    public boolean getIsFine() {
        return isFine;
    }

    /**
     * Imposta lo stato di fine del gioco.
     *
     * @param value true se il gioco è finito, false altrimenti
     */
    public void setIsFine(boolean value) {
        isFine = value;
    }

    /**
     * Aggiunge una bomba alla lista di bombe.
     *
     * @param bomba la bomba da aggiungere
     */
    public void addBombaList(Bomba bomba) {
        bombaList.add(bomba);
    }

    /**
     * Crea un giocatore.
     *
     * @param componenti i componenti del gioco
     * @param pavimento  il pavimento su cui il giocatore verrà posizionato
     */
    public void creaGiocatore(Componenti componenti, Pavimento pavimento) {
        player = new Giocatore(componenti, pavimento);
    }

    /**
     * Converte le coordinate della casella in coordinate pixel.
     *
     * @param squareCoord la coordinata della casella
     * @return la coordinata in pixel corrispondente
     */
    public int squareToPixel(int squareCoord) {
        return squareCoord * Componenti.getSquareSize();
    }

    /**
     * Muove i nemici nel campo di gioco.
     */
    public void moveNemici() {
        for (Nemici e : nemiciList) {
            Movimenti currentDirection = e.getDirezione();
            e.movimenti(currentDirection);
            if (collisionConBlocco(e) || collisionConBombe(e)) {
                e.changeDirection();
            }
            if (collisionConNemici()) {
                isFine = true;
            }
        }
    }

    /**
     * Aggiunge un listener per il pavimento.
     *
     * @param bl il listener da aggiungere
     */
    public void addFloorListener(PavListener bl) {
        pavListeners.add(bl);
    }

    /**
     * Notifica i listener che qualcosa è cambiato nel pavimento.
     */
    public void notifyListeners() {
        for (PavListener b : pavListeners) {
            b.pavimentoCambio();
        }
    }

    /**
     * Gestisce il countdown delle bombe.
     */
    public void bombCountdown() {
        esplosioneList.clear();
        bombaList.removeIf(b -> {
            b.setTempoEsplosione(b.getTempoEsplosione() - 1);
            if (b.getTempoEsplosione() == 0) {
                esplosioneList.add(b);
                return true;
            }
            return false;
        });
    }

    /**
     * Gestisce le esplosioni delle bombe.
     */
    public void gestioneEsplosione() {
        esplosioneCoords.forEach(e -> e.setDurata(e.getDurata() - 1));
        esplosioneCoords.removeIf(e -> e.getDurata() == 0);

        esplosioneList.forEach(e -> {
            int eRow = e.getRowIndex();
            int eCol = e.getColIndex();
            boolean nordOpen = true;
            boolean sudOpen = true;
            boolean ovestOpen = true;
            boolean estOpen = true;
            esplosioneCoords.add(new Esplosione(eRow, eCol));
            for (int i = 1; i < e.getExplosionRadius() + 1; i++) {
                if (eRow - i >= 0 && nordOpen) {
                    nordOpen = bombeCoordinate(eRow - i, eCol, nordOpen);
                }
                if (eRow + i < height && sudOpen) {
                    sudOpen = bombeCoordinate(eRow + i, eCol, sudOpen);
                }
                if (eCol - i >= 0 && ovestOpen) {
                    ovestOpen = bombeCoordinate(eRow, eCol - i, ovestOpen);
                }
                if (eCol + i < width && estOpen) {
                    estOpen = bombeCoordinate(eRow, eCol + i, estOpen);
                }
            }
        });
    }

    /**
     * Gestisce il caso in cui il giocatore si incrocia con un'esplosione.
     */
    public void GiocatoreEsploso() {
        if (player.isInvincible()) {
            System.out.println("Il giocatore è invincibile e non può essere esploso.");
            return;
        }
        for (Esplosione boom : esplosioneCoords) {
            if (collisioniCerchi(player, squareToPixel(boom.getColIndex()), squareToPixel(boom.getRowIndex()))) {
                isFine = true;
            }
        }
    }

	
    /**
     * Gestisce le collisioni tra i nemici e le esplosioni delle bombe.
     * Rimuove i nemici che sono colpiti dalle esplosioni indicate.
     */
    public void nemiciEsplosione() {
        esplosioneCoords.forEach(boom -> {
            nemiciList.removeIf(e -> collisioniCerchi(e, squareToPixel(boom.getColIndex()), squareToPixel(boom.getRowIndex())));
        });
    }

    /**
     * Gestisce le azioni da eseguire quando un personaggio esplode.
     * Chiamando questo metodo, vengono gestiti sia l'esplosione del giocatore che l'esplosione dei nemici.
     */
    public void personaggioEsploso() {
        GiocatoreEsploso();
        nemiciEsplosione();
    }

    /**
     * Genera blocchi che possono essere distrutti all'interno della matrice dei mattoni.
     * Questo metodo genera casualmente blocchi distruttibili nella matrice di dimensioni specificate.
     */
    private void BloccoBreakable() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                double r = Math.random();
                if (r < CAMBIO_PER_BREAKABLE_BLOCCO) {
                    mattoni[i][j] = PavMatrice.BREAKABLEBLOCK;
                }
            }
        }
        clearSpawn();
    }

    /**
     * Pulisce le posizioni di spawn all'interno della matrice dei mattoni.
     * Questo metodo reimposta le posizioni di spawn nella matrice dopo la generazione dei blocchi distruttibili.
     */
    private void clearSpawn() {
        mattoni[1][1] = PavMatrice.PAVIMENTO;
        mattoni[1][2] = PavMatrice.PAVIMENTO;
        mattoni[2][1] = PavMatrice.PAVIMENTO;
    }

    /**
     * Genera power up in posizioni casuali sulla griglia di gioco.
     *
     * @param rowIndex Indice di riga della posizione di spawn del power up
     * @param colIndex Indice di colonna della posizione di spawn del power up
     */
    private void spawnPowerup(int rowIndex, int colIndex) {
        double r = Math.random();
        System.out.println("Valore di r: " + r);
        if (r < CAMBIO_RAGGIO_RAGGIO_POWERUP) {
            powerupList.add(new BombaRaggioPU(squareToPixel(rowIndex) + Componenti.getSquareMiddle(), squareToPixel(colIndex) + Componenti.getSquareMiddle()));
            System.out.println("BombaRaggioPU creato.");
        } else if (r < CAMBIO_PER_COUNTER_POWERUP) {
            powerupList.add(new BombaCounterPU(squareToPixel(rowIndex) + Componenti.getSquareMiddle(), squareToPixel(colIndex) + Componenti.getSquareMiddle()));
            System.out.println("BombaCounterPU creato.");
        } else if (r < CAMBIO_PER_INVICIBILITA) {
            powerupList.add(new InvincibilityPowerup(squareToPixel(rowIndex) + Componenti.getSquareMiddle(), squareToPixel(colIndex) + Componenti.getSquareMiddle(), 15));
            System.out.println("InvincibilityPowerup creato.");
        }
    }

    /**
     * Genera blocchi indistruttibili e pavimenti all'interno della matrice dei mattoni.
     * Questo metodo popola la matrice con blocchi indistruttibili e definisce il perimetro con pavimenti.
     */
    private void BloccoUnbreakable() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if ((i == 0) || (j == 0) || (i == height - 1) || (j == width - 1) || i % 2 == 0 && j % 2 == 0) {
                    mattoni[i][j] = PavMatrice.UNBREAKABLEBLOCK;
                } else if (mattoni[i][j] != PavMatrice.BREAKABLEBLOCK) {
                    mattoni[i][j] = PavMatrice.PAVIMENTO;
                }
            }
        }
    }

    /**
     * Genera nemici in posizioni casuali sulla griglia di gioco.
     *
     * @param numNemici Numero di nemici da generare
     */
    private void spawnNemici(int numNemici) {
        for (int e = 0; e < numNemici; e++) {
            while (true) {
                int randRowIndex = 1 + (int) (Math.random() * (height - 2));
                int randColIndex = 1 + (int) (Math.random() * (width - 2));
                if (getPavMatrice(randRowIndex, randColIndex) != PavMatrice.PAVIMENTO) {
                    continue;
                }
                if (randRowIndex == 1 && randColIndex == 1 || randRowIndex == 1 && randColIndex == 2 || randRowIndex == 2 && randColIndex == 1) {
                    continue;
                }
                if ((randRowIndex % 2) == 0) {
                    nemiciList.add(new Nemici(squareToPixel(randColIndex) + Componenti.getSquareMiddle(), squareToPixel(randRowIndex) + Componenti.getSquareMiddle(), true));
                } else {
                    nemiciList.add(new Nemici(squareToPixel(randColIndex) + Componenti.getSquareMiddle(), squareToPixel(randRowIndex) + Componenti.getSquareMiddle(), false));
                }
                break;
            }
        }
    }

    /**
     * Verifica se c'è una collisione tra il giocatore e i nemici presenti nella lista dei nemici.
     *
     * @return true se c'è una collisione, false altrimenti
     */
    public boolean collisionConNemici() {
        return nemiciList.stream()
                .anyMatch(nemici -> collisioniCerchi(player, nemici.getX() - Componenti.getSquareMiddle(), nemici.getY() - Componenti.getSquareMiddle()));
    }

    /**
     * Verifica se c'è una collisione tra il personaggio specificato e le bombe presenti nella lista delle bombe.
     *
     * @param personaggio Personaggio per il quale verificare la collisione con le bombe
     * @return true se c'è una collisione, false altrimenti
     */
    public boolean collisionConBombe(AbstractPersonaggio personaggio) {
        boolean playerLeftBomb = true;

        for (Bomba bomba : bombaList) {
            if (personaggio instanceof Giocatore) {
                playerLeftBomb = bomba.isSconfitta();
            }
            if (playerLeftBomb && collisioniCerchi(personaggio, squareToPixel(bomba.getColIndex()), squareToPixel(bomba.getRowIndex()))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verifica se c'è una collisione tra il personaggio specificato e i blocchi non passabili presenti nella matrice dei mattoni.
     *
     * @param personaggio Personaggio per il quale verificare la collisione con i blocchi non passabili
     * @return true se c'è una collisione, false altrimenti
     */
    public boolean collisionConBlocco(AbstractPersonaggio personaggio) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (getPavMatrice(i, j) != PavMatrice.PAVIMENTO) {
                    boolean isIntersecting = intersezioni(i, j, personaggio);
                    if (isIntersecting) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Gestisce le collisioni del giocatore con i power up presenti nella lista dei power up.
     * Applica gli effetti dei power up al giocatore e rimuove il power up dalla lista.
     */
    public void collisionWithPowerup() {
        Iterator<AbstractPowerup> iterator = powerupList.iterator();
        while (iterator.hasNext()) {
            AbstractPowerup powerup = iterator.next();
            if (collisioniCerchi(player, powerup.getX() - Componenti.getSquareMiddle(), powerup.getY() - Componenti.getSquareMiddle())) {
                applyPowerupEffect(powerup, player);
                iterator.remove();
                break;
            }
        }
    }

    /**
     * Applica l'effetto del power up specificato al giocatore.
     *
     * @param powerup Power up da applicare
     * @param player Giocatore a cui applicare l'effetto del power up
     */
    public void applyPowerupEffect(AbstractPowerup powerup, Giocatore player) {
        String effectType = powerup.getEffectType();
        switch (effectType) {
            case "Invincibility":
                applyInvincibility(player, powerup);
                break;
            case "BombCounter":
                applyBombaCounter(player, powerup);
                break;
            case "BombRadius":
                applyBombaRaggio(player, powerup);
                break;
            default:
                System.out.println("Effetto non riconosciuto: " + effectType);
                break;
        }
    }

    /**
     * Applica l'effetto di invincibilità al giocatore per la durata specificata dal power up.
     *
     * @param player Giocatore a cui applicare l'invincibilità
     * @param powerup Power up di invincibilità da applicare
     */
    private void applyInvincibility(Giocatore player, AbstractPowerup powerup) {
        player.setInvincible(true);
        System.out.println("Giocatore invincibile per " + ((InvincibilityPowerup) powerup).getInvincibility() + " secondi!");

        Timer timer = new Timer(((InvincibilityPowerup) powerup).getInvincibility() * 1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                player.setInvincible(false);
                System.out.println("L'invincibilità è terminata.");
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Applica l'effetto di incremento del conteggio delle bombe al giocatore.
     *
     * @param player Giocatore a cui incrementare il conteggio delle bombe
     * @param powerup Power up di incremento del conteggio delle bombe da applicare
     */
    private void applyBombaCounter(Giocatore player, AbstractPowerup powerup) {
        player.setBombCount(player.getBombCount() + 1);
        System.out.println("Incremento Bomba: " + player.getBombCount());
    }

    /**
     * Applica l'effetto di incremento del raggio di esplosione delle bombe al giocatore.
     *
     * @param player Giocatore a cui incrementare il raggio di esplosione delle bombe
     * @param powerup Power up di incremento del raggio di esplosione delle bombe da applicare
     */
    private void applyBombaRaggio(Giocatore player, AbstractPowerup powerup) {
        player.setRaggioEsplosione(player.getRaggioEsplosione() + 1);
        System.out.println("Incremento Esplosione: " + player.getRaggioEsplosione());
    }

    /**
     * Verifica se nella casella specificata della matrice dei mattoni è presente una bomba.
     *
     * @param rowIndex Indice di riga della casella da controllare
     * @param colIndex Indice di colonna della casella da controllare
     * @return true se nella casella è presente una bomba, false altrimenti
     */
    public boolean casellaConBomba(int rowIndex, int colIndex) {
        for (Bomba b : bombaList) {
            if (b.getRowIndex() == rowIndex && b.getColIndex() == colIndex) {
                return true;
            }
        }
        return false;
    }

    /**
     * Controlla se il giocatore è esploso nell'esplosione di una bomba.
     * Se il giocatore si trova nell'esplosione di una bomba e non è invincibile, viene segnato come sconfitto.
     */
    public void checkPlayerEsploso() {
        for (Bomba bomba : bombaList) {
            if (!bomba.isSconfitta()) {
                if (!collisioniCerchi(player, squareToPixel(bomba.getColIndex()), squareToPixel(bomba.getRowIndex()))) {
                    bomba.setSconfitta(true);
                }
            }
        }
    }

    /**
     * Imposta se la bomba può esplodere tra i blocchi o meno e aggiunge le coordinate dell'esplosione.
     *
     * @param eRow Riga dell'esplosione
     * @param eCol Colonna dell'esplosione
     * @param open True se la bomba può esplodere tra i blocchi, false altrimenti
     * @return True se la bomba può esplodere, false altrimenti
     */
    private boolean bombeCoordinate(int eRow, int eCol, boolean open) {
        if (mattoni[eRow][eCol] != PavMatrice.PAVIMENTO) {
            open = false;
        }
        if (mattoni[eRow][eCol] == PavMatrice.BREAKABLEBLOCK) {
            mattoni[eRow][eCol] = PavMatrice.PAVIMENTO;
            spawnPowerup(eRow, eCol);
        }
        if (mattoni[eRow][eCol] != PavMatrice.UNBREAKABLEBLOCK) {
            esplosioneCoords.add(new Esplosione(eRow, eCol));
        }
        return open;
    }

    /**
     * Verifica se c'è una collisione tra l'oggetto personaggio e un cerchio rappresentato da coordinate x e y.
     *
     * @param personaggio Personaggio con cui verificare la collisione
     * @param x Coordinata x del centro del cerchio
     * @param y Coordinata y del centro del cerchio
     * @return true se c'è una collisione, false altrimenti
     */
    private boolean collisioniCerchi(AbstractPersonaggio personaggio, int x, int y) {
        int a = personaggio.getX() - x - Componenti.getSquareMiddle();
        int b = personaggio.getY() - y - Componenti.getSquareMiddle();
        int a2 = a * a;
        int b2 = b * b;
        double c = Math.sqrt(a2 + b2);
        return (personaggio.getSize() > c);
    }

    /**
     * Verifica se c'è un'intersezione tra un personaggio e un quadrato rappresentato dalle coordinate di riga e colonna.
     *
     * @param row Riga del quadrato
     * @param col Colonna del quadrato
     * @param personaggio Personaggio con cui verificare l'intersezione
     * @return true se c'è un'intersezione, false altrimenti
     */
    private boolean intersezioni(int row, int col, AbstractPersonaggio personaggio) {
        int characterX = personaggio.getX();
        int characterY = personaggio.getY();

        int circleRadius = personaggio.getSize() / 2;
        int squareSize = Componenti.getSquareSize();
        int squareCenterX = (col * squareSize) + (squareSize / 2);
        int squareCenterY = (row * squareSize) + (squareSize / 2);

        int circleDistanceX = Math.abs(characterX - squareCenterX);
        int circleDistanceY = Math.abs(characterY - squareCenterY);

        if (circleDistanceX > (squareSize / 2 + circleRadius)) {
            return false;
        }
        if (circleDistanceY > (squareSize / 2 + circleRadius)) {
            return false;
        }

        if (circleDistanceX <= (squareSize / 2)) {
            return true;
        }
        if (circleDistanceY <= (squareSize / 2)) {
            return true;
        }

        int cornerDistance = (circleDistanceX - squareSize / 2) ^ 2 +
                (circleDistanceY - squareSize / 2) ^ 2;

        return (cornerDistance <= (circleRadius ^ 2));
    }

    /**
     * Verifica se la partita è finita con la vittoria.
     *
     * @return true se la partita è finita con la vittoria, false altrimenti
     */
    public boolean isVittoria() {
        return nemiciList.isEmpty() && !hasBreakableBlocks();
    }

    /**
     * Verifica se ci sono blocchi distruttibili nella matrice dei mattoni.
     *
     * @return true se ci sono blocchi distruttibili, false altrimenti
     */
    private boolean hasBreakableBlocks() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (mattoni[i][j] == PavMatrice.BREAKABLEBLOCK) {
                    return true;
                }
            }
        }
        return false;
    }


}
