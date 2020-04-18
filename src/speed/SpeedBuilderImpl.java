package speed;

import movements.Movements;

/**
 * this class implements the interface SpeedBuilder and return the
 * implementation of Speed
 * 
 * @author Elisa Albertini
 *
 */
public final class SpeedBuilderImpl implements SpeedBuilder {
//TODO// current pause potrebbe anche essere spostato sotto nel return
	private final static int ISTANT_POSITIONING = 0;
	private final static int LOWER_BOUND = 100;
	private final static int DECREASE = 5;
	private final static int ACCELERATED_PAUSE = 200;
	private int pause;
	private int currentPause;
	private boolean isPause = false;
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
		this.isPause = true;
		return this;
	}

	@Override
	public Speed build() {
		check(this.isPause);
		check(!this.isBuilt);
		this.isBuilt = true;
		
		return new Speed() {

			@Override
			public void initPause() {
				currentPause = pause;
			}

			@Override
			public int getPause() {
				return currentPause;
			}

			@Override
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
			
			//TODO//choose witch one you want to use
			/*public void istantPositioning() {
				currentPause = ISTANT_POSITIONING;
			}*/

			@Override
			public void istantPositioning(Movements movement) {
				while(movement.dropDown());
			}

			public void levelUp() {
				if (this.canLowerSpeed()) {
					pause = pause - DECREASE;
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
				return pause;
			}
		};

	}
}
