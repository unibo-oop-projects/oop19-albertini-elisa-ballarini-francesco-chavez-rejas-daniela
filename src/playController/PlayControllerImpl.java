package playController;

import GameLogic.*;
import controllerManager.*;
import controls.*;
import factories.*;
import gameGraphics.*;
import gameManagement.*;
import movements.*;
import projection.*;
import sound.Sound;
import sound.*;
import speed.*;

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
		this.game = new GameImpl(this.controllerManager.getSpeedLevel(), this.controllerManager.getTempCustom());
		this.sound = new SoundImpl();
		this.speed = new SpeedImpl(this);
		this.movements = new MovementsImpl(this);
		this.gameManagement = new GameManagementImpl(this);
		this.projection = new ProjectionImpl(this);
		this.controls = new TetrisKeyListenerImpl(this.movements, this.game, this.speed, this.projection, this.sound);
		this.view = new ViewGameImpl(this, this.sound);
		this.controls.setView(this.view);
		this.controllerManager.setView(this.view);
		this.gameManagement.startPlay();//start the game
	}

	@Override
	public ControllerManager getManager() {
		this.stop();
		return this.controllerManager;
	}

	@Override
	public final void stop() {
		this.gameManagement.stopPlay();
	}

	@Override
	public final void resume() {
		this.gameManagement.resumePlay();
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
	public final GameManagement getGameManagement() {
		return this.gameManagement;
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