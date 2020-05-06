package playcontroller;

import GameLogic.Game;
import controller.Controller;
import controls.TetrisKeyListener;
import gameGraphics.ViewGame;
import gamemanagement.GameManagement;
import movements.Movements;
import projection.Projection;
import sound.Sound;
import speed.Speed;

/**
 * This class has main methods to start, stop, restart the play.
 * From this class all object created can be gotten.
 */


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
     * @return object speed
     */
    Speed getSpeed();

    /**
     * @return object game
     */
    Game getGame();

    /**
     * @return object view
     */
    ViewGame getView();

    /**
     * @return object controls
     */
    TetrisKeyListener getControls();

    /**
     * @return object movements
     */
    Movements getMovements();

    /** 
     * @return object sound
     */
    Sound getSound();

    /**
     * @return object timerManager
     */
    GameManagement getGameManagement();

    /** 
     * @return object projection
     */
    Projection getProjection();
}
