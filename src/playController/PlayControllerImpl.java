package playController;

import GameLogic.*;
import controller.*;
import controllerManager.*;
import controls.*;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import projection.*;
import speed.*;
import timer.*;

/**
 * This class Implements PlayController and extends AbstractController.
 *
 * @author Elisa Albertini
 */
public final class PlayControllerImpl extends AbstractController implements PlayController {

	private final Game game;
	private final ViewGame view;
	private final Holdbox holdbox;
	private final TetrisKeyListener controls;
	private final ControllerManager controllerManager;
	private final Speed speed;
	private final Movements movements;
	private final TimerManager timerManager;
	private final Projection projection;

	public PlayControllerImpl(ControllerManager controllerManager) {
		super(controllerManager);
		this.controllerManager = controllerManager;
		this.game = new GameImpl();
		// TODO
		this.holdbox = new HoldboxImpl();
		this.speed = new SpeedImpl(this.controllerManager.getSpeed());
		this.controls = new TetrisKeyListenerImpl(this.holdbox, this.game, this.speed);
		this.view = new ViewGameImpl(controls);
		this.movements = new MovementsImpl(this);
		this.controls.setMovements(this.movements);// I set the new object movement to the controls
		this.controls.setView(view);
		this.timerManager = new TimerManagerImpl(this);
		this.projection = new ProjectionImpl(this);
	}

	@Override
	public void createView() {
		updateViewManager(this.view);
		this.timerManager.startPlay();// start timer... so start the game
	}

	@Override
	public void backToMainMenu() {
		this.stop();// stop timer before change page
		super.backToMainMenu();
	}

	@Override
	public void stop() {
		this.timerManager.stopPlay();
	}

	@Override
	public void restart() {
		this.timerManager.restartPlay();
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
	public Holdbox getHoldBox() {
		return this.holdbox;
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
	public TimerManager getTimerManager() {
		return this.timerManager;
	}

	@Override
	public Projection getProjection() {
		return this.projection;
	}
}