package V;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;

import C.Giocatore;
import C.Nemici;
import C.Pavimento;
import M.AbstractPowerup;
import M.Avatar;
import M.Bomba;
import M.Esplosione;
import M.PavListener;
import M.PavMatrice;

/**
 * La classe Componenti estende JComponent e implementa l'interfaccia PavListener.
 * È responsabile per il disegno degli elementi grafici del gioco Bomberman.
 */
public class Componenti extends JComponent implements PavListener {

    private final static int SQUARE_SIZE = 40;
    private final static int CHARACTER_ADJUSTMENT_FOR_PAINT = 15;
    private final static int SQUARE_MIDDLE = SQUARE_SIZE / 2;
    private final static int BOMB_ADJUSTMENT_1 = 5;
    private final static int BOMB_ADJUSTMENT_2 = 10;

    private final static int PAINT_PARAMETER_13 = 13;
    private final static int PAINT_PARAMETER_15 = 15;
    private final static int PAINT_PARAMETER_17 = 17;
    private final static int PAINT_PARAMETER_18 = 18;
    private final static int PAINT_PARAMETER_19 = 19;
    private final static int PAINT_PARAMETER_20 = 20;
    private final static int PAINT_PARAMETER_24 = 24;

    private final Pavimento pavimento;
    private final AbstractMap<PavMatrice, Color> colorMap;
    private Disegno disegnoAttuale;

    /**
     * Costruttore della classe Componenti.
     *
     * @param pavimento Il pavimento del gioco su cui si basa il disegno.
     */
    public Componenti(Pavimento pavimento) {
        this.pavimento = pavimento;

        // Inizializzazione della mappa dei colori per i tipi di matrice del pavimento
        colorMap = new EnumMap<>(PavMatrice.class);
        colorMap.put(PavMatrice.PAVIMENTO, Color.GREEN);
        colorMap.put(PavMatrice.UNBREAKABLEBLOCK, Color.BLACK);
        colorMap.put(PavMatrice.BREAKABLEBLOCK, Color.RED);
    }

    /**
     * Restituisce la dimensione della casella di gioco.
     *
     * @return La dimensione della casella di gioco.
     */
    public static int getSquareSize() {
        return SQUARE_SIZE;
    }

    /**
     * Restituisce la metà della dimensione della casella di gioco.
     *
     * @return La metà della dimensione della casella di gioco.
     */
    public static int getSquareMiddle() {
        return SQUARE_MIDDLE;
    }

    /**
     * Restituisce la dimensione preferita per la componente di gioco.
     *
     * @return La dimensione preferita per la componente di gioco.
     */
    @Override
    public Dimension getPreferredSize() {
        super.getPreferredSize();
        return new Dimension(this.pavimento.getWidth() * SQUARE_SIZE, this.pavimento.getHeight() * SQUARE_SIZE);
    }

    /**
     * Metodo invocato quando il pavimento cambia, richiede un ridisegno della componente.
     */
    @Override
    public void pavimentoCambio() {
        repaint();
    }

    /**
     * Metodo che disegna tutti gli elementi grafici sulla componente.
     *
     * @param g L'oggetto Graphics utilizzato per il disegno.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        final Graphics2D g2d = (Graphics2D) g;

        // Disegna il pavimento basato sulla matrice del pavimento
        for (int rowIndex = 0; rowIndex < pavimento.getHeight(); rowIndex++) {
            for (int colIndex = 0; colIndex < pavimento.getWidth(); colIndex++) {
                g2d.setColor(colorMap.get(this.pavimento.getPavMatrice(rowIndex, colIndex)));
                if (pavimento.getPavMatrice(rowIndex, colIndex) == PavMatrice.BREAKABLEBLOCK) {
                    disegnaBreakableBlock(rowIndex, colIndex, g2d);
                } else if (pavimento.getPavMatrice(rowIndex, colIndex) == PavMatrice.UNBREAKABLEBLOCK) {
                    disegnaUnbreakableBlock(rowIndex, colIndex, g2d);
                } else {
                    disegnaPavimento(rowIndex, colIndex, g2d);
                }
            }
        }

        // Disegna il giocatore e gli avatar specifici
        switch (disegnoAttuale) {
            case GIOCATORE:
                disegnaGiocatore(pavimento.getPlayer(), g2d);
                break;
            case BLU:
                disegnaBlu(pavimento.getPlayer(), g2d);
                break;
            case NERO:
                disegnaBlack(pavimento.getPlayer(), g2d);
                break;
            case ARANCIONE:
                disegnaOrange(pavimento.getPlayer(), g2d);
                break;
            default:
                disegnaGiocatore(pavimento.getPlayer(), g2d);
                break;
        }

        // Disegna i nemici
        int counter = 0;
        for (Nemici e : pavimento.getNemiciList()) {
            if (counter % 2 == 0) {
                disegnaNemici(e, g2d);
            } else {
                disegnaNemici2(e, g2d);
            }
            counter++;
        }

        // Disegna i powerup
        for (AbstractPowerup p : pavimento.getPowerupList()) {
            String imagePath = null;
            switch (p.getEffectType()) {
                case "BombCounter":
                    imagePath = "C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Oggetti\\poweupBomb.png";
                    break;
                case "BombRadius":
                    imagePath = "C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Oggetti\\powerupEsplosione.png";
                    break;
                case "Invincibility":
                    imagePath = "C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Oggetti\\powerupInvicibilita.png";
                    break;
            }
            try {
                BufferedImage powerupImage = ImageIO.read(new File(imagePath));
                g2d.drawImage(powerupImage, p.getX() - CHARACTER_ADJUSTMENT_FOR_PAINT, p.getY() - CHARACTER_ADJUSTMENT_FOR_PAINT, null);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }

        // Disegna le bombe
        for (Bomba bomba : pavimento.getBombaList()) {
            try {
                BufferedImage bombaImage = ImageIO.read(new File("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Oggetti\\Bomba.png"));
                int bombX = pavimento.squareToPixel(bomba.getColIndex()) + BOMB_ADJUSTMENT_1;
                int bombY = pavimento.squareToPixel(bomba.getRowIndex()) + BOMB_ADJUSTMENT_1;
                g2d.drawImage(bombaImage, bombX, bombY, null);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }

        // Disegna le esplosioni
        g2d.setColor(Color.ORANGE);
        for (Esplosione tup : pavimento.getEsplosioniCoords()) {
            g2d.fillOval(pavimento.squareToPixel(tup.getColIndex()) + BOMB_ADJUSTMENT_1, pavimento.squareToPixel(tup.getRowIndex()) + BOMB_ADJUSTMENT_1, Bomba.getBOMBSIZE(), Bomba.getBOMBSIZE());
        }
    }
    
    private void disegnaBreakableBlock(int rowIndex, int colIndex, Graphics g2d){
    	// disegnare i muri che si possono distruggere
    g2d.setColor(Color.lightGray);
    g2d.fillRect(colIndex * SQUARE_SIZE, rowIndex * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
    g2d.setColor(Color.BLUE);
    g2d.drawLine(colIndex* SQUARE_SIZE+1, rowIndex*SQUARE_SIZE+10, colIndex*SQUARE_SIZE+SQUARE_SIZE, rowIndex*SQUARE_SIZE+10);
    g2d.drawLine(colIndex* SQUARE_SIZE+1, rowIndex*SQUARE_SIZE+SQUARE_MIDDLE, colIndex*SQUARE_SIZE+SQUARE_SIZE, rowIndex*SQUARE_SIZE+SQUARE_MIDDLE);
    g2d.drawLine(colIndex* SQUARE_SIZE+1, rowIndex*SQUARE_SIZE+SQUARE_MIDDLE+10, colIndex*SQUARE_SIZE+SQUARE_SIZE, rowIndex*SQUARE_SIZE+SQUARE_MIDDLE+10);
    g2d.drawLine(colIndex* SQUARE_SIZE+1, rowIndex*SQUARE_SIZE+SQUARE_SIZE, colIndex*SQUARE_SIZE+SQUARE_SIZE, rowIndex*SQUARE_SIZE+SQUARE_SIZE);

    g2d.drawLine(colIndex* SQUARE_SIZE+10, rowIndex*SQUARE_SIZE+1, colIndex*SQUARE_SIZE+10, rowIndex*SQUARE_SIZE+10);
    g2d.drawLine(colIndex* SQUARE_SIZE+SQUARE_MIDDLE+10, rowIndex*SQUARE_SIZE+1, colIndex*SQUARE_SIZE+SQUARE_MIDDLE+10, rowIndex*SQUARE_SIZE+10);

    g2d.drawLine(colIndex* SQUARE_SIZE+1, rowIndex*SQUARE_SIZE+10, colIndex*SQUARE_SIZE+1, rowIndex*SQUARE_SIZE+SQUARE_MIDDLE);
    g2d.drawLine(colIndex* SQUARE_SIZE+SQUARE_MIDDLE+1, rowIndex*SQUARE_SIZE+10, colIndex*SQUARE_SIZE+SQUARE_MIDDLE+1, rowIndex*SQUARE_SIZE+SQUARE_MIDDLE);

    g2d.drawLine(colIndex* SQUARE_SIZE+10, rowIndex*SQUARE_SIZE+1+SQUARE_MIDDLE, colIndex*SQUARE_SIZE+10, rowIndex*SQUARE_SIZE+SQUARE_MIDDLE+10);
    g2d.drawLine(colIndex* SQUARE_SIZE+SQUARE_MIDDLE+10, rowIndex*SQUARE_SIZE+1+SQUARE_MIDDLE, colIndex*SQUARE_SIZE+SQUARE_MIDDLE+10, rowIndex*SQUARE_SIZE+SQUARE_MIDDLE+10);

    g2d.drawLine(colIndex* SQUARE_SIZE+1, rowIndex*SQUARE_SIZE+SQUARE_MIDDLE+10, colIndex*SQUARE_SIZE+1, rowIndex*SQUARE_SIZE+SQUARE_SIZE);
    g2d.drawLine(colIndex* SQUARE_SIZE+SQUARE_MIDDLE+1, rowIndex*SQUARE_SIZE+SQUARE_MIDDLE+10, colIndex*SQUARE_SIZE+SQUARE_MIDDLE+1, rowIndex*SQUARE_SIZE+SQUARE_SIZE);
    }

   private void disegnaUnbreakableBlock(int rowIndex, int colIndex, Graphics g2d){
	   // disegnare i muri che non si possono distruggere
   g2d.fillRect(colIndex * SQUARE_SIZE, rowIndex * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
   g2d.setColor(Color.DARK_GRAY);
   g2d.drawLine(colIndex* SQUARE_SIZE, rowIndex*SQUARE_SIZE, colIndex*SQUARE_SIZE+SQUARE_SIZE, rowIndex*SQUARE_SIZE);
   g2d.drawLine(colIndex* SQUARE_SIZE, rowIndex*SQUARE_SIZE+SQUARE_SIZE, colIndex*SQUARE_SIZE+SQUARE_SIZE, rowIndex*SQUARE_SIZE+SQUARE_SIZE);
   g2d.drawLine(colIndex* SQUARE_SIZE, rowIndex*SQUARE_SIZE, colIndex*SQUARE_SIZE, rowIndex*SQUARE_SIZE+SQUARE_SIZE);
   g2d.drawLine(colIndex* SQUARE_SIZE+SQUARE_SIZE, rowIndex*SQUARE_SIZE, colIndex*SQUARE_SIZE+SQUARE_SIZE, rowIndex*SQUARE_SIZE+SQUARE_SIZE);
   }

   private void disegnaPavimento(int rowIndex, int colIndex, Graphics g2d){
	   try {
	        // Carica l'immagine del pavimento
	        BufferedImage pavimentoImage = ImageIO.read(new File("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Pavimento\\pavimento1.png"));
	        
	        // Disegna l'immagine del pavimento alle coordinate specificate
	        g2d.drawImage(pavimentoImage, colIndex * SQUARE_SIZE, rowIndex * SQUARE_SIZE, null);
	    } catch (IOException ex) {
	        // Gestisci l'errore se non riesci a caricare l'immagine
	        ex.printStackTrace();
	        
	    }
   }

   private void disegnaNemici(Nemici e, Graphics g2d){
	   try {
	        // Carica l'immagine del nemico
	        BufferedImage nemicoImage = ImageIO.read(new File("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Nemici\\nemico2.png"));
	        
	        // Disegna l'immagine del nemico alle coordinate specificate
	        g2d.drawImage(nemicoImage, e.getX() - CHARACTER_ADJUSTMENT_FOR_PAINT, e.getY() - CHARACTER_ADJUSTMENT_FOR_PAINT, null);
	    } catch (IOException ex) {
	        // Gestisci l'errore se non riesci a caricare l'immagine
	        ex.printStackTrace();
	    }
   }

   private void disegnaNemici2(Nemici e, Graphics g2d){
	   try {
	        // Carica l'immagine del nemico
	        BufferedImage nemicoImage = ImageIO.read(new File("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Nemici\\nemico.png"));
	        
	        // Disegna l'immagine del nemico alle coordinate specificate
	        g2d.drawImage(nemicoImage, e.getX() - CHARACTER_ADJUSTMENT_FOR_PAINT, e.getY() - CHARACTER_ADJUSTMENT_FOR_PAINT, null);
	    } catch (IOException ex) {
	        // Gestisci l'errore se non riesci a caricare l'immagine
	        ex.printStackTrace();
	    }
   }
   
   public void disegnaGiocatore(Giocatore player, Graphics g2d){
   // disegna cappello
   g2d.setColor(Color.BLUE);
   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_15, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT-2, PAINT_PARAMETER_15, PAINT_PARAMETER_15);
   // disegna corpo
   g2d.setColor(Color.WHITE);
   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT, player.getSize(), player.getSize());
   // disegna faccia 
   g2d.setColor(Color.PINK);
   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+3, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+3, player.getSize()-6, player.getSize()-6);
   // disegna occhi
   g2d.setColor(Color.BLACK);
   g2d.drawLine(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_18);
   g2d.drawLine(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_20, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_20, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_18);
   }
   
   public void disegnaBlu(Giocatore player, Graphics g2d){
	   //  disegna cappello
	   g2d.setColor(Color.BLACK);
	   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_15, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT-2, PAINT_PARAMETER_15, PAINT_PARAMETER_15);
	   // disegna corpo
	   g2d.setColor(Color.BLUE);
	   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT, player.getSize(), player.getSize());
	   // disegna faccia 
	   g2d.setColor(Color.PINK);
	   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+3, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+3, player.getSize()-6, player.getSize()-6);
	   // disegna occhi
	   g2d.setColor(Color.BLACK);
	   g2d.drawLine(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_18);
	   g2d.drawLine(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_20, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_20, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_18);
	   }
   public void disegnaBlack(Giocatore player, Graphics g2d){
	   // disegna cappello
	   g2d.setColor(Color.RED);
	   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_15, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT-2, PAINT_PARAMETER_15, PAINT_PARAMETER_15);
	   // disegna corpo
	   g2d.setColor(Color.BLACK);
	   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT, player.getSize(), player.getSize());
	   // disegna faccia 
	   g2d.setColor(Color.PINK);
	   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+3, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+3, player.getSize()-6, player.getSize()-6);
	   // disegna occhi
	   g2d.setColor(Color.BLACK);
	   g2d.drawLine(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_18);
	   g2d.drawLine(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_20, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_20, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_18);
	   }
   public void disegnaOrange(Giocatore player, Graphics g2d){
	   // disegna cappello
	   g2d.setColor(Color.RED);
	   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_15, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT-2, PAINT_PARAMETER_15, PAINT_PARAMETER_15);
	   // disegna corpo
	   g2d.setColor(Color.ORANGE);
	   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT, player.getSize(), player.getSize());
	   // disegna faccia 
	   g2d.setColor(Color.PINK);
	   g2d.fillOval(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+3, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+3, player.getSize()-6, player.getSize()-6);
	   // disegna occhi
	   g2d.setColor(Color.BLACK);
	   g2d.drawLine(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_18);
	   g2d.drawLine(player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_20, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+10, player.getX()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_20, player.getY()-CHARACTER_ADJUSTMENT_FOR_PAINT+PAINT_PARAMETER_18);
	   }
   
   /**
    * Imposta il disegno attuale per la componente.
    *
    * @param disegnoAttuale Il disegno attuale da impostare.
    */
   public void setDisegno(String avatar) {
	   // imposta il disegno dell'avatar assegnato
	   	avatar = avatar.trim();
	   
	    if (avatar.equals(Avatar.GIOCATORE.getStringValue())) {
	        this.disegnoAttuale = Disegno.GIOCATORE;
	    } else if (avatar.equals(Avatar.BLU.getStringValue())) {
	        this.disegnoAttuale = Disegno.BLU;
	    } else if (avatar.equals(Avatar.NERO.getStringValue())) {
	        this.disegnoAttuale = Disegno.NERO;
	    } else if (avatar.equals(Avatar.ARANCIONE.getStringValue())) {
	        this.disegnoAttuale = Disegno.ARANCIONE;
	    } else {
	        // Gestisci eventuali errori o impostazioni predefinite
	        System.err.println("Valore avatar non riconosciuto: " + avatar);
	        // Imposta un valore predefinito, ad esempio il disegno del giocatore standard
	        this.disegnoAttuale = Disegno.GIOCATORE;
	    }
	}
}
