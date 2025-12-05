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
 * An Audio Player for sound fx with static control for muting.
 * @author chris Chun
 * @version 1.2
 */
public final class AudioPlayer {

    /**
     * String Literal Seperator for error message.
     */
    private static final String SEPERATOR = " - ";

    /**
     * Tracks the current mute status of the audio player.
     */
    private static boolean isMuted = false;

    /**
     * A reference to the currently playing clip, or the last one started.
     * For a simple mute button that stops all *new* sounds, this is sufficient.
     * For complex looping music/background effects, a List<Clip> would be better.
     */
    private static Clip activeClip;

    private AudioPlayer() {
        super();
    }

    //--- Public Control Methods ---

    /**
     * Toggles the mute state on/off.
     */
    public static void toggleMute() {
        isMuted = !isMuted;

        // If muted, stop any currently active clip immediately.
        if (isMuted && activeClip != null) {
            activeClip.stop();
            // Optional: You might want to rewind it: activeClip.setFramePosition(0);
        }

        LOGGER.info("Audio Mute State: " + (isMuted ? "MUTED" : "UNMUTED"));
    }

    /**
     * Returns the current mute status.
     * @return true if audio is muted, false otherwise.
     */
    public static boolean isMuted() {
        return isMuted;
    }

    //--- Playback Method (Modified) ---

    /**
     * Plays a sound file from the classpath resources only if the audio is not muted.
     *
     * @param theResourcePath relative path from src to audio file
     */
    public static void playSound(final String theResourcePath) {
        if (isMuted) {
            // Do not attempt to play if muted.
            return;
        }

        // Stop the previously active clip (optional, but good for single-sound-at-a-time effects)
        if (activeClip != null && activeClip.isRunning()) {
            activeClip.stop();
        }

        try {
            // Load from classpath instead of file system
            final InputStream is = AudioPlayer.class.getResourceAsStream(theResourcePath);
            if (is != null) {
                final AudioInputStream ais =
                        AudioSystem.getAudioInputStream(new BufferedInputStream(is));

                // Get a new clip, open it, and set it as the active clip.
                final Clip clip = AudioSystem.getClip();
                clip.open(ais);
                clip.start();
                activeClip = clip; // Store the reference to control it later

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

}