package speed;

import movements.*;

/**
 * This interface models an object of type "Speed" meant to manage the quantity
 * of milliseconds the piece must wait before going down on the playground. This
 * object has five methods: a getter, a setter, a method that set the "speed" to
 * a certain speed if the player decides to use the "accelerated speed mode", a
 * method that return true if the quantity of milliseconds can be lowered or
 * false if it's not possible (there is a under bound for the quantity of
 * milliseconds) and a method to change the speed according to the level, if
 * it's possible.
 * 
 * @author Elisa Albertini
 */
public interface Speed {

	final static int ACCELERATED_SPEED = 200;
	/**
	 * this method initializes currentPause
	 */
	void initPause();

	/**
	 * this method
	 * 
	 * @return currentPause, the quantity of milliseconds to sleep before the piece
	 *         before the piece had to go down
	 */
	int getPause();

	/**
	 * this methods sets the quantity of milliseconds equal to the quantity of
	 * milliseconds for the accelerated speed
	 */
	void acceleratedSpeed();

	/**
	 * this method sets the quantity of milliseconds to zero (to create the instant
	 * positioning)
	 */
	//void istantPositioning();
	void istantPositioning(final Movements movement);

	/**
	 * this method lowers pause of a certain amount of milliseconds (decrease) when
	 * the game levels up
	 */
	/*void levelUp();
	
	int getIstantPositioning();
	
	int getAcceleratedSpeed();*/
	
	int getAbsolutePause();
}
