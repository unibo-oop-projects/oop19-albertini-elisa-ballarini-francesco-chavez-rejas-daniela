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
public interface TimerManagerBuilder {

	/**
	 * Sets the speed, which is mandatory
	 */
	TimerManagerBuilder setSpeed(Speed speed);

	/**
	 * Sets the game, which is mandatory
	 */
	TimerManagerBuilder setGame(Game game);

	/**
	 * Sets the view, which is mandatory
	 */
	TimerManagerBuilder setView(ViewGame view);
	
	/**
	 * Sets the holdbox, which is mandatory
	 */
	TimerManagerBuilder setHoldbox(Holdbox holdbox);
	
	/**
	 * Sets the controls, which is mandatory
	 */
	TimerManagerBuilder setControls(TetrisKeyListener controls);

	/**
	 * If everything is set, it build the object ThreadManager
	 */
	TimerManager build();
}
