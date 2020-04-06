package playController;

import GameLogic.*;
import controller.*;
import controllerManager.*;
import controls.*;
import gameGraphics.*;
import holdbox.*;
import speed.*;
import thread.*;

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
	private ThreadManager threadManager;
	
	public PlayControllerImpl(ControllerManager controllerManager) {
		super(controllerManager);
		this.controllerManager = controllerManager;
		this.controls = new TetrisKeyListenerImpl(this.holdbox, this.game, this.speed);
		this.view = new ViewGameImpl(controls);
		this.controls.setView(view);
		System.out.println("costruito!");
		this.createView();
		System.out.println("view");
		this.start();
		System.out.println("start");
	}
	
	@Override
	public void createView() {
		updateViewManager(this.view);
	}

	@Override
	public void backToMainMenu() {
		super.backToMainMenu();

	}

	@Override
	public void start() {
		this.initSpeed();
		this.initThreadManager();
		this.threadManager.startPlay();

	}
	
	private void initSpeed() {
		SpeedBuilder speedBuilder = new SpeedBuilderImpl();
		this.speed = speedBuilder.setPause(this.controllerManager.getSpeed()).build();
	}
	
	private void initThreadManager() {
		ThreadManagerBuilder threadManagerBuilder = new ThreadManagerBuilderImpl();
		this.threadManager = threadManagerBuilder.setSpeed(this.speed).setGame(this.game).setView(this.view).setHoldbox(this.holdbox).setControls(controls).build();
		
	}

}
