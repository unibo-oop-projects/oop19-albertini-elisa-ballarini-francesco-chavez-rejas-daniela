package speed;

/**
 * this class implements the interface Speed
 * 
 * @author Elisa Albertini
 *
 */
public class SpeedImpl implements Speed {

	private final static int ISTANT_POSITIONING = 0;
	private final static int LOWER_BOUND = 100;
	private final static int DECREASE = 5;
	private final static int ACCELERATED_PAUSE = 200;
	private int pause;
	private int currentPause;

	public SpeedImpl(int pause) {

		this.pause = pause;
		this.currentPause = this.pause;
	}

	public void initPause() {

		this.currentPause = this.pause;
	}

	public int getPause() {

		return this.currentPause;
	}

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

	public void istantPositioning() {

		this.currentPause = ISTANT_POSITIONING;
	}

	public void levelUp() {

		if (this.canLowerSpeed()) {
			this.pause = this.pause - DECREASE;
			this.currentPause = this.pause;
		}
	}

}
