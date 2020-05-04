package sound;

import java.net.*;
import javax.sound.sampled.*;

public final class SoundImpl implements Sound {

	private boolean isEnabled = true;

	@Override
	public final void play(final String soundName) {
		if (this.isEnabled) {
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
	public final void setEnable(final boolean isEnabled) {
		this.isEnabled = isEnabled;
	}

	@Override
	public boolean isEnabled() {
		return this.isEnabled;
	}

}
