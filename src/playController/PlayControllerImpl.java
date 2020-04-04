package playController;

import GameLogic.*;
import controller.*;
import controllerManager.*;
import gameGraphics.*;
import speed.*;
import thread.*;

/**
 * This class Implements PlayController and extends AbstractCOntroller
 * 
 * @author Elisa ALbertini
 */
public class PlayControllerImpl extends AbstractController implements PlayController {


	private final Game game = new GameImpl();
	private final ViewGame view = new ViewGameImpl();
	private Speed speed;
	private ThreadManager threadManager;
	//TODO //private final //comandi
	//TODO //private final //hold
	
	public PlayControllerImpl(ControllerManager controllerManager) {
		super(controllerManager);
	}
	
	@Override
	public void createView() {
		this.view.createGUI();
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
		this.speed = speedBuilder.setPause(0).build();//TODO//i need the pause!!!!
	}
	
	private void initThreadManager() {
		ThreadManagerBuilder threadManagerBuilder = new ThreadManagerBuilderImpl();
		this.threadManager = threadManagerBuilder.setSpeed(this.speed).setGame(this.game).setView(this.view).build();
		
	}

}
