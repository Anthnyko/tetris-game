package util;

import java.io.*;
import javax.sound.sampled.*;

public class AudioPlayer {
    public static void playSound(String resourcePath) {
        try {
            // Load from classpath instead of file system
            InputStream is = AudioPlayer.class.getResourceAsStream(resourcePath);
            if (is == null) {
                System.err.println("Sound file not found in resources: " + resourcePath);
                return;
            }

            AudioInputStream ais = AudioSystem.getAudioInputStream(new BufferedInputStream(is));
            Clip clip = AudioSystem.getClip();
            clip.open(ais);
            clip.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
