package playcontroller;

import controller.Controller;
import controls.TetrisKeyListener;
import gamegraphics.ViewGame;
import gamelogic.GameLogic;
import gamemanagement.GameManagement;
import movements.Movements;
import projection.Projection;
import sound.Sound;
import speed.Speed;

/**
 * This class has main methods to start, stop, restart the play. It also permits
 * to get the main objects created in that class.
 */
public interface PlayController extends Controller {

    /**
     * Stops the game.
     */
    void stop();

    /**
     * Resumes the game.
     */
    void resume();

    /**
     * Restarts the game.
     */
    void restart();

    /**
     * @return object sound
     */
    Sound getSound();

    /**
     * @return object game
     */
    GameLogic getGame();

    /**
     * @return object movements
     */
    Movements getMovements();

    /**
     * @return object speed
     */
    Speed getSpeed();

    /**
     * @return object timerManager
     */
    GameManagement getGameManagement();

    /**
     * @return object projection
     */
    Projection getProjection();

    /**
     * @return object controls
     */
    TetrisKeyListener getControls();

    /**
     * @return object view
     */
    ViewGame getView();
}
