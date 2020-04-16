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
public class PlayControllerImpl extends AbstractController implements PlayController {

	private final Game game = new GameImpl();
	private final ViewGame view;
	private final Holdbox holdbox = new HoldboxImpl();
	private final TetrisKeyListener controls;
	private final ControllerManager controllerManager;
	private Speed speed;
	private TimerManager timerManager;

	public PlayControllerImpl(ControllerManager controllerManager) {
		super(controllerManager);
		this.controllerManager = controllerManager;
		this.initSpeed();
		this.controls = new TetrisKeyListenerImpl(this.holdbox, this.game, this.speed);
		this.view = new ViewGameImpl(controls);
		this.controls.setView(view);
		System.out.println("costruito!");
		
		/*Ho tolto il richiamo a createView() da qui
		 * perchè richiamo dal controllerManager tale metodo per settare la view esternamente;
		 * ed ho spostato this.start() in this.createView()*/
		
	}

	@Override
	public void createView() {
		updateViewManager(this.view);//questo funziona se lo chiama invoke anche senza start, ma se poi chiamo start si blocca
		/*SwingUtilities.invokeLater(() -> {
			this.start();
        });*/
		this.start();
	}

	@Override
	public void backToMainMenu() {
		super.backToMainMenu();

	}

	@Override
	public void start() {
		this.initTimerManager();
		this.timerManager.startPlay();
	}
	
	@Override
	public void stop() {
		this.timerManager.stopPlay();
	}
	
	@Override
	public void restart() {
		this.timerManager.restartPlay();
	}

	private void initSpeed() {
		SpeedBuilder speedBuilder = new SpeedBuilderImpl();
		this.speed = speedBuilder.setPause(this.controllerManager.getSpeed()).build();
	}

	private void initTimerManager() {
		TimerManagerBuilder timerManagerBuilder = new TimerManagerBuilderImpl();
		this.timerManager = timerManagerBuilder.setSpeed(this.speed).setGame(this.game).setView(this.view)
				.setHoldbox(this.holdbox).setControls(controls).build();

	}
}