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
     *  String Literal for error message.
     */
    private static final String ERR_BAD_FORMAT = "Unsupported audio file format: ";

    /**
     *  String Literal for error message.
     */
    private static final String ERR_404 = "Error reading audio file: ";

    /**
     * String Literal for error message.
     */
    private static final String ERR_AUDIO_LINE_NOT_AVAIL = "Audio line unavailable :";

    /**
     * String Literal for error message.
     */
    private static final String ERR_AUDIO_LINE_CANT_READ = "Audio line cant read :";

    /**
     * Private constructor.
     * Simple one-off audio sounds are meant to be accessed statically.
     */
    private AudioPlayer() {
        super();
    }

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
        if (!isMuted) {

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
                    LOGGER.warning(ERR_404 + theResourcePath);
                }

            } catch (final UnsupportedAudioFileException e) {
                LOGGER.severe(ERR_BAD_FORMAT + theResourcePath
                        + SEPERATOR + e.getMessage());
            } catch (final IOException e) {
                LOGGER.severe(ERR_AUDIO_LINE_CANT_READ + theResourcePath
                        + SEPERATOR + e.getMessage());
            } catch (final LineUnavailableException e) {
                LOGGER.severe(ERR_AUDIO_LINE_NOT_AVAIL  + e.getMessage());
            }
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
        // Do not attempt to play if muted.
        if (!isMuted) {

            // Sound effects do not need to stop the previously active one-off clip,
            // as they are typically short and can overlap.
            // We only need to ensure the clip reference is updated.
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
                    LOGGER.warning(ERR_404 + theResourcePath);
                }

            } catch (final UnsupportedAudioFileException e) {
                LOGGER.severe(ERR_BAD_FORMAT + theResourcePath
                        + SEPERATOR + e.getMessage());
            } catch (final IOException e) {
                LOGGER.severe(ERR_AUDIO_LINE_CANT_READ + theResourcePath
                        + SEPERATOR + e.getMessage());
            } catch (final LineUnavailableException e) {
                LOGGER.severe(ERR_AUDIO_LINE_NOT_AVAIL + e.getMessage());
            }
        }
    }

}