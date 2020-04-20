package speed;

import movements.Movements;

/**
 * this class implements the interface SpeedBuilder and return the
 * implementation of Speed
 * 
 * @author Elisa Albertini
 *
 */
public final class SpeedImpl implements Speed {
	private final static int ISTANT_POSITIONING = 0;
	private final static int LOWER_BOUND = 100;
	private final static int DECREASE = 5;
	private final static int ACCELERATED_PAUSE = 200;
	private int pause;
	private int currentPause;
	
	public SpeedImpl(final int pause){
		this.pause = pause;
		this.currentPause = this.pause;
	}

	@Override
	public void initPause() {
		this.currentPause = this.pause;
	}

	@Override
	public int getPause() {
		return this.currentPause;
	}

	@Override
	public void acceleratedSpeed() {
		this.currentPause = ACCELERATED_PAUSE;
	}

	/**
	 * this method
	 * 
	 * @return if it's possible to lower the quantity of milliseconds (pause cannot
	 *         fall below 100 ms)
	 */
	private boolean canLowerSpeed() {
		if (this.pause <= LOWER_BOUND)
			return false;
		return true;

	}

	// TODO//choose witch one you want to use
	/*
	 * public void istantPositioning() { currentPause = ISTANT_POSITIONING; }
	 */

	@Override
	public void istantPositioning(final Movements movement) {
		while (movement.dropDown())
			;
	}

	public void levelUp() {
		if (this.canLowerSpeed()) {
			this.pause = this.pause - DECREASE;
		}
	}

	@Override
	public int getIstantPositioning() {
		return ISTANT_POSITIONING;
	}

	@Override
	public int getAcceleratedSpeed() {
		return ACCELERATED_PAUSE;
	}

	@Override
	public int getAbsolutePause() {
		return this.pause;
	}
}
