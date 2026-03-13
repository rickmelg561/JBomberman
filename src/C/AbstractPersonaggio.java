package C;


/**
 * AbstractPersonaggio rappresenta un personaggio astratto nel gioco.
 * Ogni personaggio ha coordinate x e y, una dimensione fissa, e può muoversi
 * in diverse direzioni.
 */
public class AbstractPersonaggio {
    private final static int SIZE = 30;
    private int x;
    private int y;
    private int pixels;

    /**
     * Costruttore di AbstractPersonaggio.
     *
     * @param x la coordinata x iniziale
     * @param y la coordinata y iniziale
     * @param pixels il numero di pixel per movimento
     */
    protected AbstractPersonaggio(int x, int y, int pixels) {
        this.x = x;
        this.y = y;
        this.pixels = pixels;
    }

    /**
     * Movimenti rappresenta le direzioni di movimento possibili per un personaggio.
     */
    public enum Movimenti {
        /**
         * Movimento verso il basso.
         */
        GIU(0, 1),
        
        /**
         * Movimento verso l'alto.
         */
        SU(0, -1),
        
        /**
         * Movimento verso destra.
         */
        DX(1, 0),
        
        /**
         * Movimento verso sinistra.
         */
        SX(-1, 0);

        private final int deltaX;
        private final int deltaY;

        /**
         * Costruttore di Movimenti.
         *
         * @param deltaX il cambiamento della coordinata x
         * @param deltaY il cambiamento della coordinata y
         */
        Movimenti(final int deltaX, final int deltaY) {
            this.deltaX = deltaX;
            this.deltaY = deltaY;
        }
    }

    /**
     * Esegue il movimento del personaggio nella direzione specificata.
     *
     * @param movimenti la direzione del movimento
     */
    public void movimenti(Movimenti movimenti) {
        y += movimenti.deltaY * pixels;
        x += movimenti.deltaX * pixels;
    }

    /**
     * Esegue il movimento di ritorno del personaggio nella direzione opposta specificata.
     *
     * @param direzioneOcc la direzione opposta del movimento
     */
    public void MovimentiBack(Movimenti direzioneOcc) {
        if (direzioneOcc == Movimenti.GIU) {
            movimenti(Movimenti.SU);
        } else if (direzioneOcc == Movimenti.SU) {
            movimenti(Movimenti.GIU);
        } else if (direzioneOcc == Movimenti.SX) {
            movimenti(Movimenti.DX);
        } else if (direzioneOcc == Movimenti.DX) {
            movimenti(Movimenti.SX);
        }
    }

    /**
     * Restituisce la dimensione del personaggio.
     *
     * @return la dimensione del personaggio
     */
    public int getSize() {
        return SIZE;
    }

    /**
     * Restituisce la coordinata x del personaggio.
     *
     * @return la coordinata x
     */
    public int getX() {
        return x;
    }

    /**
     * Restituisce la coordinata y del personaggio.
     *
     * @return la coordinata y
     */
    public int getY() {
        return y;
    }

    /**
     * Restituisce l'indice della colonna corrente del personaggio.
     *
     * @return l'indice della colonna
     */
    public int getColIndex() {
        return Pavimento.pixelToSquare(x);
    }

    /**
     * Restituisce l'indice della riga corrente del personaggio.
     *
     * @return l'indice della riga
     */
    public int getRowIndex() {
        return Pavimento.pixelToSquare(y);
    }
}
