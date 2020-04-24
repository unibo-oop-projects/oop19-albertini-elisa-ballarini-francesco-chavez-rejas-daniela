package controllerManager;

import java.util.List;
import java.util.Optional;

import GameLogic.Block;

//import java.io.File;

import factories.EnumFactory;
import login.Player;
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
	 * @param speed: an integer that set the milliseconds of pause, at the beginning of the game, between a piece and the next one given. 
	 */
	void setSpeed(int speed);
	
	/**
	 * @param loggedPlayer: if there is no a logged user, it will be set, otherwise the current logged user will be logged out.
	 */
	void setPlayer(Optional<Player> loggedPlayer);
	
	/**
	 * @return the current logged user as a Player or an Optional.Empty if there is none.
	 */
	Optional<Player> getPlayer();
	
	/**
	 * @param newBlock: new piece that can be used during the game by he user if he is no logged.
	 */
	void setTempCustom(Block newBlock);
	
	/**
	 * @return a list of pieces that has been made run time by the user. //TODO is correct the description?
	 */
	Optional<List<Block>> getTempCustom();
	
	/**
	 * If there are custom piece lists not empty this method add all the elements present on a new list
	 * that can be used during the game if the user chose the option.
	 */
//	void mergeCustom();
}
