package playController;

import GameLogic.*;
import controller.*;
import controllerManager.*;
import controls.*;
import factories.EnumFactory;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import projection.*;
import speed.*;
import timer.*;

/**
 * This class Implements PlayController and extends AbstractController.
 */
public final class PlayControllerImpl extends AbstractController implements PlayController {
//TODO// la hold la tengo solo per la classe di frank che altrimenti da errore. Tuttavia andrebbe levata.
	private final Game game;
	private final Holdbox holdbox;
	private final TetrisKeyListener controls;
	private final ViewGame view;
	private final ControllerManager controllerManager;//quello che mi restituisce questo lo devo mettere in game//TODO
	private final Speed speed;
	private final Movements movements;
	private final TimerManager timerManager;
	private final Projection projection;

	public PlayControllerImpl(ControllerManager controllerManager) {
		super(controllerManager);
		this.controllerManager = controllerManager;
		//TODO
		this.game = new GameImpl(this.controllerManager.getSpeedLevel(), this.controllerManager.getTempCustom());
		// TODO
		this.holdbox = new HoldboxImpl();
		this.speed = new SpeedImpl(this);
		this.movements = new MovementsImpl(this);
		this.timerManager = new TimerManagerImpl(this);
		this.projection = new ProjectionImpl(this);
		this.controls = new TetrisKeyListenerImpl(this.movements, this.holdbox, this.game, this.speed, this.projection);
		this.view = new ViewGameImpl(this);
		this.controls.setView(this.view);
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
	public void resume() {
		this.timerManager.restartPlay();
	}
	
	@Override
	public void restart() {
		//TODO
		this.stop();
		this.controllerManager.setController(EnumFactory.Settings);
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

	/*@Override
	public Holdbox getHoldBox() {
		return this.holdbox;
	}*/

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