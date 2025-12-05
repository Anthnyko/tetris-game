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
 * An Audio Player for sound fx with static control for muting and looping background music.
 * @author chris Chun
 * @version 1.3
 */
public final class AudioPlayer {

    /**
     * String Literal Seperator for error message.
     */
    private static final String SEPERATOR = " - ";

    /**
     * Tracks the current mute status of the audio player.
     */
    private static boolean isMuted;

    /**
     * A reference to the currently playing clip (for one-off sound effects).
     */
    private static Clip activeClip;

    /**
     * Dedicated reference for the looping background music clip.
     */
    private static Clip myBackgroundMusicClip;
    /**
     *
     */
    private boolean isLooped = false;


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
                myBackgroundMusicClip = AudioSystem.getClip();
                myBackgroundMusicClip.open(ais);
                isLooped = theLoop;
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

    //--- Public Control Methods ---

    /**
     * Toggles the mute state on/off.
     */
    public static void toggleMute() {
        isMuted = !isMuted;

        // If muted, stop any currently active clips immediately.
        if (isMuted) {
            if (activeClip != null) {
                activeClip.stop();
            }
            if (myBackgroundMusicClip != null) {
                myBackgroundMusicClip.stop();
            }
        } else {
            // If unmuted, restart the background music if it was previously playing.
            if (myBackgroundMusicClip != null) {
                myBackgroundMusicClip.setFramePosition(0); // Rewind to start
                myBackgroundMusicClip.loop(Clip.LOOP_CONTINUOUSLY);
            }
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

    //--- Background Music Control ---

    /**
     * Plays a sound file continuously in a loop for background music.
     * This clip is managed separately from one-off sound effects.
     * * @param theResourcePath relative path from src to the music file
     */
    public static void playBackgroundMusic(final String theResourcePath) {
        // Stop any existing music first
        stopBackgroundMusic();

        if (isMuted) {
            return;
        }

        try {
            final InputStream is = AudioPlayer.class.getResourceAsStream(theResourcePath);
            if (is != null) {
                final AudioInputStream ais =
                        AudioSystem.getAudioInputStream(new BufferedInputStream(is));

                final Clip clip = AudioSystem.getClip();
                clip.open(ais);

                // IMPORTANT: Set the clip to loop indefinitely
                clip.loop(Clip.LOOP_CONTINUOUSLY);

                myBackgroundMusicClip = clip; // Store reference

            } else {
                LOGGER.warning("Music file not found in resources: " + theResourcePath);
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
     * Stops and closes the background music clip.
     */
    public static void stopBackgroundMusic() {
        if (myBackgroundMusicClip != null) {
            myBackgroundMusicClip.stop();
            myBackgroundMusicClip.close();
            myBackgroundMusicClip = null;
        }
    }

    //--- Playback Method for Sound Effects ---

    /**
     * Plays a sound file from the classpath resources only if the audio is not muted.
     * This is for one-off sound effects (like line clears or drops).
     *
     * @param theResourcePath relative path from src to audio file
     */
    public static void playSound(final String theResourcePath) {
        if (isMuted) {
            // Do not attempt to play if muted.
            return;
        }

        // Sound effects do not need to stop the previously active one-off clip,
        // as they are typically short and can overlap. We only need to ensure the clip reference is updated.

        try {
            // Load from classpath instead of file system
            final InputStream is = AudioPlayer.class.getResourceAsStream(theResourcePath);
            if (is != null) {
                final AudioInputStream ais =
                        AudioSystem.getAudioInputStream(new BufferedInputStream(is));

                // Get a new clip, open it, and start it. We don't need to close it,
                // the JVM will garbage collect short-lived clips eventually.
                final Clip clip = AudioSystem.getClip();
                clip.open(ais);
                clip.start();
                activeClip = clip; // Store the reference (mainly for potential immediate mute)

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
        myBackgroundMusicClip.start();
        myBackgroundMusicClip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stopBGM() {
        myBackgroundMusicClip.stop();
    }

}