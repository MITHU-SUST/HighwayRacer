import java.io.File;
import javax.sound.sampled.*;

public class MusicPlayer {

    Clip clip;

    public void playMusic(String filePath) {
        try {
            File musicFile = new File(filePath);

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);

            clip = AudioSystem.getClip();
            clip.open(audioStream);

            clip.loop(Clip.LOOP_CONTINUOUSLY); 
            clip.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopMusic() {
        if (clip != null) {
            clip.stop();
        }
    }
}