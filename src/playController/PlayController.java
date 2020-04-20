package playController;

import GameLogic.Game;
/**
 * Interface extends Cntroller to control the start of the main game
 * 
 * @author Elisa Albertini
 */
import controller.*;
import controls.TetrisKeyListener;
import gameGraphics.ViewGame;
import holdbox.Holdbox;
import movements.Movements;
import speed.Speed;
import timer.TimerManager;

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

}
