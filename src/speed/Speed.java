package speed;

//TODO interfaccia?
/**
 * @author Elisa Albertini
 * 
 *         this class create an object of type "speed" meant to manage the
 *         quantity of milliseconds the piece must wait before going down on the
 *         playground. This object has five methods: a getter, a setter, a
 *         method that set the "speed" to a certain speed if the player decides
 *         to use the "accelerated speed mode", a method that return true if the
 *         quantity of milliseconds can be lowered or false if it's not possible
 *         (there is a under bound for the quantity of milliseconds) and a
 *         method to change the speed according to the level, if it's possible.
 */
public class Speed {

	private final static int ISTANT_POSITIONING = 0;
	private final static int LOWER_BOUND = 100;
	private final static int DECREASE = 5;
	private final static int ACCELERATED_PAUSE = 200;
	private int pause;
	private int currentPause;

	public Speed(int pause) {

		this.pause = pause;
	}

	/**
	 * this method
	 * 
	 * @return currentPause, the quantity of milliseconds to sleep before the piece
	 *         before the piece had to go down
	 */
	public int getPause() {

		return this.pause;
	}

	/**
	 * this method sets the quantity of milliseconds
	 * 
	 * @param pause, the new quantity of milliseconds
	 */
	private void setCurrentPause(int pause) {

		this.currentPause = pause;
	}

	/**
	 * this methods sets the quantity of milliseconds equal to the quantity of
	 * milliseconds for the accelerated speed
	 */
	public void acceleratedSpeed() {

		this.setCurrentPause(Speed.ACCELERATED_PAUSE);
	}

	/**
	 * this method
	 * 
	 * @return if it's possible to lower the quantity of milliseconds (pause cannot
	 *         fall below 100 ms)
	 */
	private boolean canLowerSpeed() {

		if (this.pause <= Speed.LOWER_BOUND)
			return false;
		return true;

	}

	/**
	 * this method lowers pause of a certain amount of milliseconds (decrease) when
	 * the game levels up
	 */
	public void levelUp() {
		if (this.canLowerSpeed())
			this.pause = this.pause - Speed.DECREASE;
	}

	/**
	 * this method sets the quantity of milliseconds to zero (to create the instant
	 * positioning)
	 */
	public void istantPositioning() {

		this.currentPause = Speed.ISTANT_POSITIONING;
	}

	/**
	 * this method initializes currentPause
	 */
	public void initPause() {

		this.currentPause = this.pause;
	}

}
