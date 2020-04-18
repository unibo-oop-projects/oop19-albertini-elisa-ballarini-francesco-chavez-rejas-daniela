package timer;

import playController.PlayController;

/**
 * this interface models the builder for the object TimerManager
 * 
 * @author Elisa Albertini
 *
 */
public interface TimerManagerBuilder {


	/**
	 * Sets the controller, which is mandatory
	 */
	TimerManagerBuilder setController(PlayController playController);

	/**
	 * If everything is set, it build the object ThreadManager
	 */
	TimerManager build();
}
