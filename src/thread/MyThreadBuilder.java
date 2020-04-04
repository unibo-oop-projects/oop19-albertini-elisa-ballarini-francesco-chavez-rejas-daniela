package thread;

import GameLogic.*;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import speed.*;

public interface MyThreadBuilder {

	/**
	 * Sets the speed, which is mandatory
	 */
	MyThreadBuilder setSpeed(Speed speed);
	
	/**
	 * Sets the movements, which is mandatory
	 */
	MyThreadBuilder setMoviments(Movements movements);
	
	/**
	 * Sets the game, which is mandatory
	 */
	MyThreadBuilder setGame(Game game);
	
	/**
	 * Sets the view, which is mandatory
	 */
	MyThreadBuilder setView(ViewGame view);
	
	
	/**
	 * Sets the holdbox, which is mandatory
	 */
	MyThreadBuilder setHoldbox(Holdbox holdbox);

	/**
	 * If everything is set, it build the object ThreadManager
	 */
	Runnable build();
	
}
