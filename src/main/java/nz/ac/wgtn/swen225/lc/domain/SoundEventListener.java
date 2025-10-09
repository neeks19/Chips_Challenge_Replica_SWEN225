package nz.ac.wgtn.swen225.lc.domain;

public interface SoundEventListener {
	void playMove();
    void playPickup();
    void playOpenDoor();
    void playLockedDoor();
    void playKeyPickup();
    void playStung();
    void playWin();
    void playAmbient();
}
