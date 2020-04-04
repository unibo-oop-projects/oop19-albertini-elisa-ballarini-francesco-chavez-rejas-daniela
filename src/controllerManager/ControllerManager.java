package controllerManager;

//import java.io.File;

import factories.EnumFactory;
import view.View;

/**
 * Interface of the controller manager of the application.
 */
public interface ControllerManager {
	
	/**
	 * @param switchController: enum that identify which controller will take over the application.
	 */
	void setController(EnumFactory switchController);
	
	/**
	 * @param view: specific view to show at the user.
	 */
	void setView(View view);
	
	/**
	 * @return an integer that is the milliseconds of pause between a piece and the next one at the beginning of the game.
	 */
	int getSpeed();
	
	/**
	 * @param speed: an integer that set the milliseconds of pause between a piece and the next one at the beginning of the game.
	 */
	void setSpeed(int speed);
	
//	File getFileCustomPiece();
	
}
