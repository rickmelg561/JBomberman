package V;
import javax.swing.*;

import M.Avatar;

import java.awt.*;
import java.awt.Color;
/**
 * JFrame che rappresenta la schermata di gestione del profilo utente.
 * Fornisce funzionalità per selezionare un avatar, gestire il nome del giocatore,
 * visualizzare le statistiche e tornare al menu principale.
 */
public class ProfileView extends JFrame {
    private JButton selectAvatarButton;
    private JButton selectPlayerButton;
    private JButton statisticsButton;
    private JButton menuButton;

    private JLabel vittorieLabel;
    private JLabel sconfitteLabel;
    private JLabel partiteGiocateLabel;

    private JPanel vittoriePanel;
    private JPanel sconfittePanel;
    private JPanel partiteGiocatePanel;

    private JTextField playerNameField;
    private JPanel namePanel;
    private JButton saveNameButton;

    private JComboBox<Avatar> avatarBox;

    /**
     * Costruttore della classe ProfileView che inizializza la finestra di gestione del profilo.
     * Imposta il titolo della finestra, l'icona di sfondo e posiziona i componenti grafici per
     * selezionare l'avatar, gestire il nome del giocatore e visualizzare le statistiche.
     */
    public ProfileView() {
        setTitle("Profile Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 640);

        // Caricamento e scalatura dell'immagine di sfondo
        ImageIcon backgroundIcon = new ImageIcon("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Immagini\\Schermata\\gestioneProfilo\\profilo.jpg");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(800, 640, Image.SCALE_SMOOTH);
        backgroundIcon = new ImageIcon(backgroundImage);
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, 800, 640);

        // Creazione del pannello per i pulsanti e i componenti grafici
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(null);

        // Creazione dei pulsanti per selezionare avatar, gestire nome, statistiche e tornare al menu
        selectAvatarButton = new JButton("Seleziona Avatar");
        selectPlayerButton = new JButton("Seleziona Nome");
        statisticsButton = new JButton("Statistiche");
        menuButton = new JButton("Torna al Menù");

        Dimension buttonSize = new Dimension(150, 40);
        selectAvatarButton.setPreferredSize(buttonSize);
        selectPlayerButton.setPreferredSize(buttonSize);
        statisticsButton.setPreferredSize(buttonSize);
        menuButton.setPreferredSize(buttonSize);

        selectAvatarButton.setBounds(100, 150, 150, 40);
        selectPlayerButton.setBounds(100, 200, 150, 40);
        statisticsButton.setBounds(100, 250, 150, 40);
        menuButton.setBounds(100, 300, 150, 40);

        // Aggiunta dei pulsanti al pannello principale
        buttonPanel.add(selectAvatarButton);
        buttonPanel.add(selectPlayerButton);
        buttonPanel.add(statisticsButton);
        buttonPanel.add(menuButton);

        // Creazione e configurazione dei pannelli per le statistiche
        vittoriePanel = new JPanel();
        vittoriePanel.setOpaque(false);
        vittoriePanel.setBackground(Color.GREEN);
        vittoriePanel.setBounds(100, 400, 150, 40);
        vittorieLabel = new JLabel();
        vittorieLabel.setForeground(Color.BLACK);
        vittoriePanel.add(vittorieLabel);

        sconfittePanel = new JPanel();
        sconfittePanel.setOpaque(false);
        sconfittePanel.setBackground(Color.RED);
        sconfittePanel.setBounds(100, 450, 150, 40);
        sconfitteLabel = new JLabel();
        sconfitteLabel.setForeground(Color.BLACK);
        sconfittePanel.add(sconfitteLabel);

        partiteGiocatePanel = new JPanel();
        partiteGiocatePanel.setOpaque(false);
        partiteGiocatePanel.setBackground(Color.WHITE);
        partiteGiocatePanel.setBounds(100, 500, 180, 40);
        partiteGiocateLabel = new JLabel();
        partiteGiocateLabel.setForeground(Color.BLACK);
        partiteGiocatePanel.add(partiteGiocateLabel);

        // Creazione e configurazione del pannello per il nome del giocatore
        namePanel = new JPanel();
        namePanel.setOpaque(false);
        namePanel.setBounds(470, 450, 150, 100);
        namePanel.setVisible(false);
        playerNameField = new JTextField();
        playerNameField.setColumns(15);
        namePanel.add(playerNameField);

        saveNameButton = new JButton("Salva Nome");
        saveNameButton.setBounds(470, 500, 150, 40);
        saveNameButton.setVisible(false);

        // Creazione e configurazione della casella di selezione dell'avatar
        avatarBox = new JComboBox<>(Avatar.values());
        avatarBox.setBounds(500, 150, 150, 40);
        avatarBox.setVisible(false);

        // Aggiunta dei componenti grafici al pannello principale
        buttonPanel.add(avatarBox);
        buttonPanel.add(namePanel);
        buttonPanel.add(vittoriePanel);
        buttonPanel.add(sconfittePanel);
        buttonPanel.add(partiteGiocatePanel);
        buttonPanel.add(saveNameButton);

        // Impostazione del layout della finestra e aggiunta del pannello con sfondo
        setContentPane(backgroundLabel);
        setLayout(new BorderLayout());
        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
        revalidate();
        repaint();
    }

    /**
     * Restituisce il pulsante per selezionare un avatar.
     *
     * @return JButton per selezionare l'avatar.
     */
    public JButton getSelectAvatarButton() {
        return selectAvatarButton;
    }

    /**
     * Restituisce la casella di selezione dell'avatar.
     *
     * @return JComboBox per selezionare un avatar.
     */
    public JComboBox<Avatar> getAvatarBoxButton() {
        return avatarBox;
    }

    /**
     * Restituisce l'avatar selezionato come stringa.
     *
     * @return Stringa rappresentante l'avatar selezionato.
     */
    public String getSelectedAvatar() {
        Object selectedItem = avatarBox.getSelectedItem();
        if (selectedItem instanceof Avatar) {
            return ((Avatar) selectedItem).getStringValue();
        } else {
            return Avatar.GIOCATORE.getStringValue();
        }
    }

    /**
     * Restituisce il pulsante per selezionare il nome del giocatore.
     *
     * @return JButton per selezionare il nome del giocatore.
     */
    public JButton getSelectPlayerButton() {
        return selectPlayerButton;
    }

    /**
     * Restituisce il nome inserito nel campo di testo per il nome del giocatore.
     *
     * @return Stringa rappresentante il nome del giocatore.
     */
    public String getPlayerName() {
        return this.playerNameField.getText();
    }

    /**
     * Restituisce il pulsante per visualizzare le statistiche.
     *
     * @return JButton per visualizzare le statistiche.
     */
    public JButton getStatisticsButton() {
        return statisticsButton;
    }

    /**
     * Restituisce il pulsante per tornare al menu principale.
     *
     * @return JButton per tornare al menu principale.
     */
    public JButton getMenuButton() {
        return menuButton;
    }

    /**
     * Restituisce il pulsante per salvare il nome del giocatore.
     *
     * @return JButton per salvare il nome del giocatore.
     */
    public JButton getsaveNameButton() {
        return saveNameButton;
    }

    /**
     * Aggiorna le statistiche visualizzate nella schermata.
     *
     * @param vittorie       Numero di vittorie da visualizzare.
     * @param sconfitte      Numero di sconfitte da visualizzare.
     * @param partiteGiocate Numero di partite giocate da visualizzare.
     */
    public void updateStatistics(int vittorie, int sconfitte, int partiteGiocate) {
        vittoriePanel.setOpaque(true);
        this.vittorieLabel.setText("Numero di vittorie: " + vittorie);
        sconfittePanel.setOpaque(true);
        this.sconfitteLabel.setText("Numero di sconfitte: " + sconfitte);
        partiteGiocatePanel.setOpaque(true);
        this.partiteGiocateLabel.setText("Numero di partite giocate: " + partiteGiocate);
    }

    /**
     * Mostra il pannello per inserire il nome del giocatore.
     */
    public void showNamePanel() {
        namePanel.setVisible(true);
        saveNameButton.setVisible(true);
    }

    /**
     * Nasconde il pannello per inserire il nome del giocatore.
     */
    public void closeNamePanel() {
        namePanel.setVisible(false);
        saveNameButton.setVisible(false);
    }

    /**
     * Mostra la casella di selezione dell'avatar.
     */
    public void showAvatarPanel() {
        avatarBox.setVisible(true);
    }
}
