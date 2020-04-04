package thread;

import GameLogic.*;
import gameGraphics.ViewGame;
import speed.*;

/**
 * this interface models the builder for the object ThreadManager
 * 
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
	 * Sets the view, which is mandatory
	 */
	ThreadManagerBuilder setView(ViewGame view);

	/**
	 * If everything is set, it build the object ThreadManager
	 */
	ThreadManager build();
}
