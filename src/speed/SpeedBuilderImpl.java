package speed;

/**
 * this class implements the interface SpeedBuilder and return the
 * implementation of Speed
 * 
 * @author Elisa Albertini
 *
 */
public class SpeedBuilderImpl implements SpeedBuilder {

	private final static int ISTANT_POSITIONING = 0;
	private final static int LOWER_BOUND = 100;
	private final static int DECREASE = 5;
	private final static int ACCELERATED_PAUSE = 200;
	private int pause;
	private int currentPause;
	private boolean isInitialized = false;
	private boolean isBuilt = false;

	public static void check(boolean bool) {
		if (!bool)
			throw new IllegalStateException();
	}

	@Override
	public SpeedBuilder setPause(int pause) {

		check(!this.isBuilt);
		this.pause = pause;
		this.currentPause = this.pause;
		this.isInitialized = true;
		return this;
	}

	@Override
	public Speed build() {
		check(this.isInitialized);
		check(!this.isBuilt);
		this.isBuilt = true;
		return new Speed() {

			public void initPause() {

				currentPause = pause;
			}

			public int getPause() {

				return currentPause;
			}

			public void acceleratedSpeed() {

				currentPause = ACCELERATED_PAUSE;
			}

			/**
			 * this method
			 * 
			 * @return if it's possible to lower the quantity of milliseconds (pause cannot
			 *         fall below 100 ms)
			 */
			private boolean canLowerSpeed() {

				if (pause <= LOWER_BOUND)
					return false;
				return true;

			}

			public void istantPositioning() {

				currentPause = ISTANT_POSITIONING;
			}

			public void levelUp() {

				if (canLowerSpeed()) {
					pause = pause - DECREASE;
					currentPause = pause;
				}
			}
		};

	}
}
