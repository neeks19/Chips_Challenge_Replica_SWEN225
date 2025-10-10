package nz.ac.wgtn.swen225.lc.renderer;

import javax.sound.sampled.*;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages game audio playback, including sound effects and background music.
 *
 * @author Ajay Kumar
 * @studentID 300661099
 */
public class SoundManager {

    /** Stores loaded sound clips for reuse. */
    private final Map<String, Clip> soundClips = new HashMap<>();
    /** The currently playing background music clip. */
    private Clip backgroundClip;

    // Sound file paths (relative to resources/audio/)
    private static final String AMBIENT = "audio/background3.wav";
    private static final String MOVE = "audio/soundMove.wav";
    private static final String LOCKED_DOOR = "audio/soundLocked.wav";
    private static final String OPEN_DOOR = "audio/soundOpen.wav";
    private static final String KEY_PICKUP = "audio/soundKeyPickup.wav";
    private static final String PICKUP = "audio/soundPickup.wav";
    private static final String CHAP_STUNG = "audio/soundStung.wav";
    private static final String WIN = "audio/soundWin.wav";

    /**
     * Loads a sound clip from the given resource path.
     *
     * @param resourcePath the path to the audio resource
     * @return the loaded Clip
     * @throws IOException if the resource cannot be loaded
     * @throws UnsupportedAudioFileException if the audio format is not supported
     * @throws LineUnavailableException if a line cannot be opened
     */
    private Clip loadClip(String resourcePath) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        if (soundClips.containsKey(resourcePath)) {
            return soundClips.get(resourcePath);
        }
        try (InputStream stream = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
            if (stream == null) throw new IOException("Resource not found: " + resourcePath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(stream);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            soundClips.put(resourcePath, clip);
            return clip;
        }
    }

    /**
     * Plays a sound effect from the specified resource path.
     *
     * @param resourcePath the path to the audio resource
     */
    private void playSound(String resourcePath) {
        try {
            Clip clip = loadClip(resourcePath);
            if (clip.isRunning()) clip.stop();
            clip.setFramePosition(0);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Plays the ambient background music in a loop.
     */
    public void playAmbient() {
        try {
            if (backgroundClip != null && backgroundClip.isRunning()) backgroundClip.stop();
            backgroundClip = loadClip(AMBIENT);
            backgroundClip.setFramePosition(0);
            FloatControl volume = (FloatControl) backgroundClip.getControl(FloatControl.Type.MASTER_GAIN);
            volume.setValue(-10.0f);
            backgroundClip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Stops the ambient background music if it is playing.
     */
    public void stopAmbient() {
        if (backgroundClip != null && backgroundClip.isRunning()) backgroundClip.stop();
    }

    /** Plays the move sound effect. */
    public void playMove() { playSound(MOVE); }

    /** Plays the locked door sound effect. */
    public void playLockedDoor() { playSound(LOCKED_DOOR); }

    /** Plays the open door sound effect. */
    public void playOpenDoor() { playSound(OPEN_DOOR); }

    /** Plays the key pickup sound effect. */
    public void playKeyPickup() { playSound(KEY_PICKUP); }

    /** Plays the generic pickup sound effect. */
    public void playPickup() { playSound(PICKUP); }

    /** Plays the sound effect when Chap is stung. */
    public void playStung() { playSound(CHAP_STUNG); }

    /** Plays the win sound effect. */
    public void playWin() { playSound(WIN); }

    /**
     * Checks if any sound is currently playing.
     *
     * @return true if any sound clip is running, false otherwise
     */
    public boolean isAnySoundRunning() {
        return soundClips.values().stream().anyMatch(Clip::isRunning);
    }
}