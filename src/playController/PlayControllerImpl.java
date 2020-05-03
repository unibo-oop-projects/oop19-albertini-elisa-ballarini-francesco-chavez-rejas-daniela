package playController;

import GameLogic.*;
import controllerManager.*;
import controls.*;
import factories.EnumFactory;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import projection.*;
import sound.Sound;
import sound.SoundImpl;
import speed.*;
import timer.*;
import view.View;

/**
 * This class Implements PlayController.
 */
public final class PlayControllerImpl implements PlayController {
//TODO// la hold la tengo solo per la classe di frank che altrimenti da errore. Tuttavia andrebbe levata.
	private final Game game;
	private final Holdbox holdbox;
	private final TetrisKeyListener controls;
	private final ViewGame view;
	private final ControllerManager controllerManager;
	private final Speed speed;
	private final Movements movements;
	private final TimerManager timerManager;
	private final Projection projection;
	private final Sound sound;

	public PlayControllerImpl(ControllerManager controllerManager) {
		//super(controllerManager);
		this.controllerManager = controllerManager;
		this.game = new GameImpl(this.controllerManager.getSpeedLevel(), this.controllerManager.getTempCustom());
		this.sound = new SoundImpl();
		// TODO
		this.holdbox = new HoldboxImpl();
		// TODO
		this.speed = new SpeedImpl(this);
		this.movements = new MovementsImpl(this);
		this.timerManager = new TimerManagerImpl(this);
		this.projection = new ProjectionImpl(this);
		this.controls = new TetrisKeyListenerImpl(this.movements, this.holdbox, this.game, this.speed, this.projection,
				this.sound);
		this.view = new ViewGameImpl(this, this.sound);
		this.controls.setView(this.view);
		this.controllerManager.setView(this.view);
		this.timerManager.startPlay();
	}
	
//	@Override
//	public View createView() {
//		//TODO//non so quanto possa funzionare il fatto che prima parta il timer e poi la gui
//		this.timerManager.startPlay();//start the game
//		return this.view;//start the view
//	}

	@Override
	public ControllerManager getManager() {
		return this.controllerManager;
	}

	/*@Override
	public final void createView() {
		updateViewManager(this.view);
		this.timerManager.startPlay();// start timer... so start the game
	}

	@Override
	public final void backToMainMenu() {
		this.stop();// stop timer before change page
		super.backToMainMenu();
	}*/

	@Override
	public final void stop() {
		this.timerManager.stopPlay();
	}

	@Override
	public final void resume() {
		this.timerManager.restartPlay();
	}

	@Override
	public final void restart() {
		this.stop();
		this.controllerManager.setController(EnumFactory.SETTINGS);
	}

	@Override
	public final Speed getSpeed() {
		return this.speed;
	}

	@Override
	public final Game getGame() {
		return this.game;
	}

	@Override
	public final ViewGame getView() {
		return this.view;
	}

	@Override
	public final TetrisKeyListener getControls() {
		return this.controls;
	}

	@Override
	public final Movements getMovements() {
		return this.movements;
	}

	@Override
	public final TimerManager getTimerManager() {
		return this.timerManager;
	}

	@Override
	public final Sound getSound() {
		return this.sound;
	}

	@Override
	public final Projection getProjection() {
		return this.projection;
	}
}