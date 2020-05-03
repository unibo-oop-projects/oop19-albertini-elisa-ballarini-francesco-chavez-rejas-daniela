package sound;

import java.net.*;
import javax.sound.sampled.*;

public final class SoundImpl implements Sound {

	private boolean isEnable = true;

	@Override
	public final void play(String soundName) {
		if (this.isEnable) {
			final URL url = ClassLoader.getSystemResource(soundName);
			final Clip clip;
			final AudioInputStream inputSound;
			try {
				clip = AudioSystem.getClip();
				inputSound = AudioSystem.getAudioInputStream(url);
				clip.open(inputSound);
				clip.start();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Override
	public final void setEnable() {
		this.isEnable = !this.isEnable;
	}

	@Override
	public boolean isEnabled() {
		return this.isEnable;
	}

}
