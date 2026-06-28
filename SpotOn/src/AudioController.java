import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class AudioController {

    private String hitPath;
    private String missPath;
    private String disappearPath;

    public AudioController() {
        hitPath = new File("assets/hit.mp3").toURI().toString();
        missPath = new File("assets/miss.mp3").toURI().toString();
        disappearPath = new File("assets/disappear.mp3").toURI().toString();
    }

    private void playSound(String path) {
        try {
            Media media = new Media(path);
            MediaPlayer player = new MediaPlayer(media);
            player.setVolume(0.8);
            player.play();
        } catch (Exception e) {
            System.out.println("Sound error");
        }
    }

    public void playHit() {
        playSound(hitPath);
    }

    public void playMiss() {
        playSound(missPath);
    }

    public void playDisappear() {
        playSound(disappearPath);
    }
}