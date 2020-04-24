package playController;

/**
 * Interface extends Controller to control the start of the main game
 * 
 * @author Elisa Albertini
 */
import GameLogic.*;
import controller.*;
import controls.*;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import projection.*;
import speed.*;
import timer.*;

public interface PlayController extends Controller {

	/**
	 * This method stops the game
	 */
	void stop();

	/**
	 * This method restarts the game
	 */
	void restart();

	/**
	 * this method
	 * 
	 * @return speed
	 */
	Speed getSpeed();

	/**
	 * this method
	 * 
	 * @return game
	 */
	Game getGame();

	/**
	 * this method
	 * 
	 * @return view
	 */
	ViewGame getView();

	/**
	 * this method
	 * 
	 * @return holdbox
	 */
	Holdbox getHoldBox();

	/**
	 * this method
	 * 
	 * @return controls
	 */
	TetrisKeyListener getControls();
	
	/**
	 * this method
	 * 
	 * @return movements
	 */
	Movements getMovements();
	
	/**
	 * this method
	 * 
	 * @return timerManager
	 */
	TimerManager getTimerManager();
	
	//TODO non so se servirà
	/**
	 * this method
	 * 
	 * @return projection
	 */
	Projection getProjection();

}
