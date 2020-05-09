package manager;

import java.util.List;
import java.util.Optional;

import GameLogic.Block;

//import java.io.File;

import factories.EnumFactory;
import level.Levels;
import login.Player;
import view.View;

/**
 * Interface of the controller manager of the application.
 */
public interface ControllerManager {

    /**
     * @param switchController : enum that identify which controller will take over
     *                         the application.
     */
    void setController(EnumFactory switchController);

    /**
     * @param view : specific view to show at the user.
     */
    void setView(View view);

    /**
     * @return a Levels enum that is the start level of the game choosen by the
     *         user.
     */
    Levels getSpeedLevel();

    /**
     * @param speedLevel : a Level enum that identifies the start level that will be
     *                   set at the beginning of the game .
     */
    void setSpeed(Levels speedLevel);

    /**
     * @param loggedPlayer : if there is no a logged user, it will be set, otherwise
     *                     the current logged user will be logged out.
     */
    void setPlayer(Optional<Player> loggedPlayer);

    /**
     * @return the current logged user as a Player or an Optional.Empty if there is
     *         none.
     */
    Optional<Player> getPlayer();

///**
//* @param newBlock: new piece that can be used during the game by he user if he is no logged.
//*/
//void setTempCustom(Block newBlock);

    /**
     * @return a list of pieces that has been made run time by the user. //TODO is
     *         correct the description?
     */
    Optional<List<Block>> getTempCustom();

    /**
     * Method that initializes the run time list of custom pieces.
     */
    void initRtCustomList();

    /**
     * @return the current list of run-time pieces made byt the user.
     */
    Optional<List<Block>> getRtCustom();

    /**
     * Method that update the list of custom pieces made by the user that will be used during the game.
     * 
     * @param gameStartList : the current list that will be updated.
     */
    void setTempCustom(Optional<List<Block>> gameStartList);

///**
//* If there are custom piece lists not empty this method add all the elements present on a new list
//* that can be used during the game if the user choose the option.
//*/
//void mergeCustom();
}
