package thread;


import GameLogic.*;
import speed.*;

/**
 * this interface models the builder for the object ThreadManager
 * @author Elisa Albertini
 *
 */
public interface ThreadManagerBuilder {

	/**
	 * Sets the speed, which is mandatory
	 */
	ThreadManagerBuilder setSpeed(Speed speed);
	
	/**
	 * Sets the game, which is mandatory
	 */
	ThreadManagerBuilder setGame(Game game);
	
	/**
	 * If everything is set, it build the object ThreadManager 
	 */
	ThreadManager build();	
}
