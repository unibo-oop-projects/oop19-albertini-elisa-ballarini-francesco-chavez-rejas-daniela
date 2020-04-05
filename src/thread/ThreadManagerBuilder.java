package thread;

import GameLogic.*;
import controls.TetrisKeyListener;
import gameGraphics.*;
import holdbox.*;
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
	 * Sets the holdbox, which is mandatory
	 */
	ThreadManagerBuilder setHoldbox(Holdbox holdbox);
	
	/**
	 * Sets the controls, which is mandatory
	 */
	ThreadManagerBuilder setControls(TetrisKeyListener controls);

	/**
	 * If everything is set, it build the object ThreadManager
	 */
	ThreadManager build();
}
