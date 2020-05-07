package sound;

import java.io.IOException;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public final class SoundImpl implements Sound {

    private boolean isEnabled;

    public SoundImpl() {
        this.isEnabled = true;
    }

    @Override
    public void play(final String soundName) {
        if (this.isEnabled) {
            //TODO
//            new Thread(() -> {
//                try {
//                    final URL url = ClassLoader.getSystemResource(soundName);
//                    final Clip clip;
//                    try (AudioInputStream inputSound = AudioSystem.getAudioInputStream(url)) {
//                        clip = AudioSystem.getClip();
//                        clip.open(inputSound);
//                        clip.start();
//
//                    }
//
//                } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
//                    e.printStackTrace();
//                }
//            }).start();
            try {
                final URL url = ClassLoader.getSystemResource(soundName);
                final Clip clip;
                try (AudioInputStream inputSound = AudioSystem.getAudioInputStream(url)) {
                    clip = AudioSystem.getClip();
                    clip.open(inputSound);
                    clip.start();

                }

            } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void setEnable(final boolean isEnabled) {
        this.isEnabled = isEnabled;
    }

    @Override
    public boolean isEnabled() {
        return this.isEnabled;
    }

}
