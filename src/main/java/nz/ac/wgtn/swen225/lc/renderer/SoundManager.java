package nz.ac.wgtn.swen225.lc.renderer;

import javax.sound.sampled.*;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages game audio playback.
 */
public class SoundManager {

    private final Map<String, Clip> soundClips = new HashMap<>();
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

    public void stopAmbient() {
        if (backgroundClip != null && backgroundClip.isRunning()) backgroundClip.stop();
    }

    public void playMove() { playSound(MOVE); }
    public void playLockedDoor() { playSound(LOCKED_DOOR); }
    public void playOpenDoor() { playSound(OPEN_DOOR); }
    public void playKeyPickup() { playSound(KEY_PICKUP); }
    public void playPickup() { playSound(PICKUP); }
    public void playStung() { playSound(CHAP_STUNG); }
    public void playWin() { playSound(WIN); }

    public boolean isAnySoundRunning() {
        return soundClips.values().stream().anyMatch(Clip::isRunning);
    }
}