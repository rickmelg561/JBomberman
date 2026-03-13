package C;

/**
 * La classe Nemici rappresenta i nemici nel gioco, che si muovono in direzioni
 * specifiche e possono cambiare direzione quando necessario.
 */
public class Nemici extends AbstractPersonaggio {
    protected Movimenti direzione;

    /**
     * Costruttore della classe Nemici.
     *
     * @param x la coordinata X iniziale del nemico
     * @param y la coordinata Y iniziale del nemico
     * @param verticale determina se il nemico si muoverà verticalmente
     */
    public Nemici(int x, int y, boolean verticale) {
        super(x, y, 1);
        direzione = randomDir(verticale);
    }

    /**
     * Cambia la direzione del nemico.
     */
    public void changeDirection() {
        if (direzione == Movimenti.GIU) {
            direzione = Movimenti.SU;
        } else if (direzione == Movimenti.SU) {
            direzione = Movimenti.GIU;
        } else if (direzione == Movimenti.SX) {
            direzione = Movimenti.DX;
        } else {
            direzione = Movimenti.SX;
        }
    }

    /**
     * Restituisce la direzione corrente del nemico.
     *
     * @return la direzione corrente del nemico
     */
    public Movimenti getDirezione() {
        return direzione;
    }

    /**
     * Assegna una direzione casuale al nemico, basata su se il movimento è verticale o orizzontale.
     *
     * @param vertical determina se il movimento è verticale
     * @return una direzione casuale
     */
    protected Movimenti randomDir(boolean vertical) {
        assert Movimenti.values().length == 4;
        int pick = (int) (Math.random() * (Movimenti.values().length - 2));
        if (vertical) {
            return Movimenti.values()[pick];
        } else {
            return Movimenti.values()[pick + 2];
        }
    }
}

