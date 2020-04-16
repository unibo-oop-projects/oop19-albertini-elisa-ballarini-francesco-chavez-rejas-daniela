package playController;

/**
 * Interface extends Cntroller to control the start of the main game
 * 
 * @author Elisa Albertini
 */
import controller.*;

public interface PlayController extends Controller {

	/**
	 * This method starts the game
	 */
	void start();
	
	/**
	 * This method stops the game
	 */
	void stop();
	
	/**
	 * This method restarts the game
	 */
	void restart();
	
}
