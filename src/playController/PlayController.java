package playController;

/**
 * This class has main methods to start, stop, restart the play.
 * From this class all object created can be gotten.
 */
import GameLogic.*;
import controller.*;
import controls.*;
import gameGraphics.*;
import movements.*;
import projection.*;
import sound.Sound;
import speed.*;
import timer.*;

public interface PlayController extends Controller {

	/**
	 * This method stops the game.
	 */
	void stop();

	/**
	 * This method resume the game.
	 */
	void resume();

	/**
	 * This method restart the game.
	 */
	void restart();

	/**
	 * this method
	 * 
	 * @return object speed
	 */
	Speed getSpeed();

	/**
	 * this method
	 * 
	 * @return object game
	 */
	Game getGame();

	/**
	 * this method
	 * 
	 * @return object view
	 */
	ViewGame getView();

	/**
	 * this method
	 * 
	 * @return object holdbox
	 */
	// Holdbox getHoldBox();

	/**
	 * this method
	 * 
	 * @return object controls
	 */
	TetrisKeyListener getControls();

	/**
	 * this method
	 * 
	 * @return object movements
	 */
	Movements getMovements();

	/**
	 * this method
	 * 
	 * @return object sound
	 */
	Sound getSound();

	/**
	 * this method
	 * 
	 * @return object timerManager
	 */
	TimerManager getTimerManager();
	
	/**
	 * this method
	 * 
	 * @return object projection
	 */
	Projection getProjection();
}
