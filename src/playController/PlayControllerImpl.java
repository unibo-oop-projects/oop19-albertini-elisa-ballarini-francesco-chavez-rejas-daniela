package playController;

import GameLogic.*;
import controller.*;
import controllerManager.*;
import controls.*;
import gameGraphics.*;
import holdbox.*;
import speed.*;
import timer.*;

/**
 * This class Implements PlayController and extends AbstractCOntroller
 *
 * @author Elisa ALbertini
 */
public final class PlayControllerImpl extends AbstractController implements PlayController {

	private final Game game;
	private final ViewGame view;
	private final Holdbox holdbox;
	private final TetrisKeyListener controls;
	private final ControllerManager controllerManager;
	private final SpeedBuilder speedBuilder;
	private final Speed speed;
	private final TimerManagerBuilder timerManagerBuilder;
	private final TimerManager timerManager;

	public PlayControllerImpl(ControllerManager controllerManager) {
		super(controllerManager);
		this.controllerManager = controllerManager;
		this.game = new GameImpl();
		this.holdbox = new HoldboxImpl();
		this.speedBuilder = new SpeedBuilderImpl();
		this.speed = speedBuilder.setPause(this.controllerManager.getSpeed()).build();
		this.controls = new TetrisKeyListenerImpl(this.holdbox, this.game, this.speed);
		this.view = new ViewGameImpl(controls);
		this.controls.setView(view);
		this.timerManagerBuilder = new TimerManagerBuilderImpl();
		this.timerManager = timerManagerBuilder.setController(this).build();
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

}