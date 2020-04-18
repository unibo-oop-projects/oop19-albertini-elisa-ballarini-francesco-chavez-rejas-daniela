package timer;

import playController.PlayController;

/**
 * this interface models the builder for the object MyTimer
 * 
 * @author Elisa Albertini
 *
 */
public interface MyTimerBuilder {

	/**
	 * Sets the controller, which is mandatory
	 */
	MyTimerBuilder setController(PlayController playController);
	
	/**
	 * If everything is set, it build the object MyTimer
	 */
	MyTimer build();
	
}
