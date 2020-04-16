package timer;

import GameLogic.*;
import controls.TetrisKeyListener;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import speed.*;

/**
 * this interface models the builder for the object MyTimer
 * 
 * @author Elisa Albertini
 *
 */
public interface MyTimerBuilder {

	/**
	 * Sets the speed, which is mandatory
	 */
	MyTimerBuilder setSpeed(Speed speed);
	
	/**
	 * Sets the movements, which is mandatory
	 */
	MyTimerBuilder setMoviments(Movements movements);
	
	/**
	 * Sets the game, which is mandatory
	 */
	MyTimerBuilder setGame(Game game);
	
	/**
	 * Sets the view, which is mandatory
	 */
	MyTimerBuilder setView(ViewGame view);
	
	
	/**
	 * Sets the holdbox, which is mandatory
	 */
	MyTimerBuilder setHoldbox(Holdbox holdbox);
	
	/**
	 * Sets the controls, which is mandatory
	 */
	MyTimerBuilder setControls(TetrisKeyListener controls);

	/**
	 * If everything is set, it build the object MyTimer
	 */
	MyTimer build();
	
}
