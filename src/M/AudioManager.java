package M;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import java.io.File;
import java.io.IOException;

/**
 * Gestisce la riproduzione e l'arresto di file audio attraverso un'istanza singleton.
 */
public class AudioManager {
    
    private static AudioManager instance; // Istanza singleton dell'AudioManager
    private Clip audioClip; // Clip audio per la riproduzione del file audio
    
    /**
     * Restituisce l'istanza singleton dell'AudioManager.
     *
     * @return L'istanza singleton dell'AudioManager
     */
    public static AudioManager getInstance() {
        if (instance == null)
            instance = new AudioManager();
        return instance;
    }

    /**
     * Costruttore privato per creare un nuovo AudioManager.
     */
    private AudioManager() {
        // Costruttore vuoto
    }

    /**
     * Avvia la riproduzione di un file audio specificato.
     *
     * @param filename Nome del file audio da riprodurre
     */
    public void playMusic(String filename) {
        try {
            File file = new File("C:\\Users\\rsmr0\\eclipse-workspace\\JBomber\\Audio", filename);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            audioClip = AudioSystem.getClip();
            audioClip.open(audioStream);
            audioClip.loop(Clip.LOOP_CONTINUOUSLY); // Riproduce il file audio in loop continuo
            audioClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Ferma la riproduzione del file audio corrente, se attiva.
     */
    public void stopMusic() {
        if (audioClip != null && audioClip.isOpen()) {
            audioClip.stop();
        }
    }
}

