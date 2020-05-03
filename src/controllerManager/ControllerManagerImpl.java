package controllerManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.swing.SwingUtilities;

import GameLogic.Block;
import controller.Controller;
import factories.EnumFactory;
import factories.FactoryController;
import level.Levels;
import login.Player;
import utility.Utils;
import view.View;
import viewManager.ViewManager;
import viewManager.ViewManagerImpl;

//TODO Check: inserito final nei campi ovunque
//TODO Check: aggiunto in setController: this.setView
public class ControllerManagerImpl implements ControllerManager {
	
	private Levels speed = Utils.getDefaultSpeed();
	private Controller currentController;
	private final ViewManager viewManager;
	private Optional<Player> player;
	private Optional<List<Block>> tempCustom;
	private Optional<List<Block>> rtCustom;
	
	public ControllerManagerImpl() {
		this.viewManager = new ViewManagerImpl();
		this.player = Optional.empty();
		this.tempCustom = Optional.empty();
		this.rtCustom = Optional.empty();
		System.out.println("Setto dal controlManager il controller di default");
		this.setController(Utils.getDefaultController());
	}
	
	@Override
	public void setController(final EnumFactory typeController) {
		System.out.println("-->Cambio controller");
		this.currentController = FactoryController.createController(typeController, this);
//		SwingUtilities.invokeLater(() -> {
//			this.setView(this.currentController.createView());
//        });
//		System.out.println("-->creo view associata");
	}

	@Override
	public void setView(final View view) {
		this.viewManager.setView(view);
	}
	
	@Override
	public Levels getSpeedLevel() {
		return speed;
	}

	@Override
	public void setSpeed(final Levels speedLevel) {
		this.speed = speedLevel;
	}

	@Override
	public void setPlayer(final Optional<Player> loggedPlayer) {
		this.player = loggedPlayer;
		System.out.println("[ControllerManager.setPlayer] isEmpty: "+ this.player.isEmpty());

	}

	@Override
	public Optional<Player> getPlayer() {
		return this.player;
	}

	@Override
	public Optional<List<Block>> getTempCustom() {
		return this.tempCustom;
	}

	@Override
	public void initRtCustomList() {
		this.rtCustom = Optional.of(new ArrayList<>());
	}

	@Override
	public Optional<List<Block>> getRtCustom() {
		return this.rtCustom;
	}

	@Override
	public void setTempCustom(final List<Block> gameStartList) {
		if(this.tempCustom.isEmpty()) {
			this.tempCustom = Optional.of(new ArrayList<>());
		}
		this.tempCustom.get().addAll(gameStartList);
	}
	
	//TODO Decomment if the join option of the 2 lists is avaliable
//	public void merge() {
//		if (this.startCustom.isEmpty()) {
//			if(this.player.get().getCustomPiece().size() > 0) {
//				this.startCustom.get().addAll(this.player.get().getCustomPiece());
//			}
//			if (this.tempCustom.isPresent()) {
//				this.startCustom.get().addAll(this.tempCustom.get());
//			}
//		}
//	}
}
