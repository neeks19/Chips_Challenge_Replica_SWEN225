package nz.ac.wgtn.swen225.lc.renderer;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages game audio playback.
 */
public class SoundManager {

    private final Map<String, Clip> soundClips = new HashMap<>();
    private Clip backgroundClip;

    // Sound file paths (all in resources/)

    // sound file paths
    private static final String AUDIO_PATH = "team1-chips-challenge/src/main/resources/audio/";
    private static final String AMBIENT = AUDIO_PATH + "background3.wav";
    private static final String MOVE = AUDIO_PATH + "soundMove2.wav";
    private static final String LOCKED_DOOR = AUDIO_PATH + "soundLocked.wav";
    private static final String OPEN_DOOR = AUDIO_PATH + "soundOpen.wav";
    private static final String KEY_PICKUP = AUDIO_PATH + "soundKeyPickup.wav";
    private static final String PICKUP = AUDIO_PATH + "soundPickup.wav";
    private static final String CHAP_STUNG = AUDIO_PATH + "soundStung.wav";
    private static final String WIN = AUDIO_PATH + "soundWin.wav";

    private Clip loadClip(String path) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        if (soundClips.containsKey(path)) {
            return soundClips.get(path);
        }
        File file = new File(path);
        AudioInputStream stream = AudioSystem.getAudioInputStream(file);
        Clip clip = AudioSystem.getClip();
        clip.open(stream);
        soundClips.put(path, clip);
        return clip;
    }

    private void playSound(String path) {
        try {
            Clip clip = loadClip(path);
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