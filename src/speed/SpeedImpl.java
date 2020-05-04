package speed;

import playController.*;
import timer.*;

/**
 * This class implements the interface Speed.
 */
public final class SpeedImpl implements Speed {
	private final PlayController playController;
	private int currentPause;

	public SpeedImpl(final PlayController playController) {
		this.playController = playController;
		this.currentPause = this.playController.getGame().getScore().getLevel().getSpeed();
	}

	@Override
	public final void initPause() {
		this.currentPause = this.playController.getGame().getScore().getLevel().getSpeed();
	}

	@Override
	public final int getPause() {
		return this.currentPause;
	}

	@Override
	public final void acceleratedSpeed() {
		this.currentPause = ACCELERATED_SPEED;
	}

	@Override
	public final void istantPositioning() {
		this.playController.stop();
		while (this.playController.getMovements().dropDown());
		this.playController.getTimerManager().timerDeathAndCreation(TimerManager.DEAD_PLACE);
	}

}
