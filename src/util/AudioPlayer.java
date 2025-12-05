package util;

import static view.GlobalConst.LOGGER;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;


/**
 * An Audio Player for sound fx.
 * @author chris Chun
 * @version 1.1
 */
public final class AudioPlayer {

    /**
     * String Literal Seperator for error message.
     */
    private static final String SEPERATOR = " - ";

    private static Clip bgmClip;
    private boolean loop = false;


    private AudioPlayer() {
        super();
    }

    public AudioPlayer(final String theResourcePath, final boolean theLoop) {
        try {
            // Load from classpath instead of file system
            final InputStream is = AudioPlayer.class.getResourceAsStream(theResourcePath);
            if (is != null) {
                final AudioInputStream ais =
                        AudioSystem.getAudioInputStream(new BufferedInputStream(is));
                bgmClip = AudioSystem.getClip();
                bgmClip.open(ais);
                loop = theLoop;
            } else {
                LOGGER.warning("Sound file not found in resources: " + theResourcePath);
            }

        } catch (final UnsupportedAudioFileException e) {
            LOGGER.severe("Unsupported audio file format: " + theResourcePath
                    + SEPERATOR + e.getMessage());
        } catch (final IOException e) {
            LOGGER.severe("Error reading audio file: " + theResourcePath
                    + SEPERATOR + e.getMessage());
        } catch (final LineUnavailableException e) {
            LOGGER.severe("Audio line unavailable: " + e.getMessage());
        }

    }

    /**
     * Plays a sound file from the classpath resources.
     *
     * @param theResourcePath relative path from src to audio file
     */
    public static void playSound(final String theResourcePath) {
        try {
            // Load from classpath instead of file system
            final InputStream is = AudioPlayer.class.getResourceAsStream(theResourcePath);
            if (is != null) {
                final AudioInputStream ais =
                        AudioSystem.getAudioInputStream(new BufferedInputStream(is));
                final Clip clip = AudioSystem.getClip();
                clip.open(ais);
                clip.start();
            } else {
                LOGGER.warning("Sound file not found in resources: " + theResourcePath);
            }

        } catch (final UnsupportedAudioFileException e) {
            LOGGER.severe("Unsupported audio file format: " + theResourcePath
                    + SEPERATOR + e.getMessage());
        } catch (final IOException e) {
            LOGGER.severe("Error reading audio file: " + theResourcePath
                    + SEPERATOR + e.getMessage());
        } catch (final LineUnavailableException e) {
            LOGGER.severe("Audio line unavailable: " + e.getMessage());
        }
    }


    public void loopBGM() {
        bgmClip.start();
        bgmClip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stopBGM() {
        bgmClip.stop();
    }

}