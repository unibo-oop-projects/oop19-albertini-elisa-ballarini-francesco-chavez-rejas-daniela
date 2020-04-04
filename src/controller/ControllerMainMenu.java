package controller;

import factories.EnumFactory;

/**
 * Specific interface for the controller of the Main menu of the application.
 */
public interface ControllerMainMenu extends Controller {
	
	/**
	 * @param typeController type of controller that will take over the application.
	 */
	void changeController(EnumFactory typeController);

}
