import java.io.File;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class GameSound {

    private Clip clip;

    public GameSound(){

    }

    public void playSound(String filePath) {
        try {
            AudioInputStream ais =
                    AudioSystem.getAudioInputStream(new File(filePath));
            Clip clip = AudioSystem.getClip();
            clip.open(ais);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopSound(){
        if(clip == null)
            return;
        clip.stop();
    }

    public void loop(){
        if(clip == null)return;
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }



}
