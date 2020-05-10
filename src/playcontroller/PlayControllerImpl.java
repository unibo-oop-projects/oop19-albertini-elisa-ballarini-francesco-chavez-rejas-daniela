package playcontroller;

import GameLogic.Game;
import GameLogic.GameImpl;
import controls.TetrisKeyListener;
import controls.TetrisKeyListenerImpl;
import factories.EnumFactory;
import gamegraphics.ViewGame;
import gamegraphics.ViewGameImpl;
import gamemanagement.GameManagement;
import gamemanagement.GameManagementImpl;
import manager.ControllerManager;
import movements.Movements;
import movements.MovementsImpl;
import projection.Projection;
import projection.ProjectionImpl;
import sound.Sound;
import sound.SoundImpl;
import speed.Speed;
import speed.SpeedImpl;

/**
 * This class Implements PlayController.
 */
public final class PlayControllerImpl implements PlayController {
    private final Game game;
    private final TetrisKeyListener controls;
    private final ViewGame view;
    private final ControllerManager controllerManager;
    private final Speed speed;
    private final Movements movements;
    private final GameManagement gameManagement;
    private final Projection projection;
    private final Sound sound;

    public PlayControllerImpl(final ControllerManager controllerManager) {
        this.controllerManager = controllerManager;
        //create all the objects required for the game implementation
        this.sound = new SoundImpl();
        this.game = new GameImpl(this.controllerManager.getSpeedLevel(), this.controllerManager.getTempCustom(), this.sound);
        this.movements = new MovementsImpl(this.game);
        this.speed = new SpeedImpl(this.game, this.movements);
        this.gameManagement = new GameManagementImpl(this);
        this.projection = new ProjectionImpl(this.game);
        this.controls = new TetrisKeyListenerImpl(this);
        this.view = new ViewGameImpl(this);
        // set view
        this.controls.setView(this.view);
        this.controllerManager.setView(this.view);
        // start the game
        this.gameManagement.startPlay(); 
    }

    @Override
    public ControllerManager getManager() {
        //stop the timer before changing controller
        this.stop();
        return this.controllerManager;
    }

    @Override
    public void stop() {
        this.gameManagement.stopPlay();
    }

    @Override
    public void resume() {
        this.gameManagement.resumePlay();
    }

    @Override
    public void restart() {
        this.stop();
        this.controllerManager.setController(EnumFactory.SETTINGS);
    }

    @Override
    public Speed getSpeed() {
        return this.speed;
    }

    @Override
    public Game getGame() {
        return this.game;
    }

    @Override
    public ViewGame getView() {
        return this.view;
    }

    @Override
    public TetrisKeyListener getControls() {
        return this.controls;
    }

    @Override
    public Movements getMovements() {
        return this.movements;
    }

    @Override
    public GameManagement getGameManagement() {
        return this.gameManagement;
    }

    @Override
    public Sound getSound() {
        return this.sound;
    }

    @Override
    public Projection getProjection() {
        return this.projection;
    }
}
