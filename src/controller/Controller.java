package controller;

/**
 * General interface for each controller.
 */
public interface Controller {
	
	/**
	 * Method that creates the specific view for the specific controller 
	 * and update the current view displayed by the ViewManager. 
	 */
	void createView();
	
	/**
	 * Methods to come back to the main view of the application.
	 */
	void backToMainMenu();

}
