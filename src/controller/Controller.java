package controller;

/**
 * @author Daniela Chavez Rejas
 * 
 *  General interface for each controller.
 *
 */
public interface Controller {
	
	/**
	 * Init specific view for the specific controller. 
	 */
	void createView();
	
	void backToMainMenu();

}
