package controller;

import controllerManager.ControllerManager;
import utility.Utils;
import view.View;

/**
 * General interface for each controller.
 */
public interface Controller {
	
	
//	/**
//	 * @return the specific view created from the controller.
//	 */
//	View createView(); 
	
	/**
	 * @return the controller manager of the application.
	 */
	ControllerManager getManager();
	
	/**
	 * Methods to come back to the main view of the application.
	 */
	default void backToMenu() {
		getManager().setController(Utils.getDefaultController());
	}

}
