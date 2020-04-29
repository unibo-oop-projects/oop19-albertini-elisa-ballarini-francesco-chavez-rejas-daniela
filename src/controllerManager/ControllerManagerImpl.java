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

public class ControllerManagerImpl implements ControllerManager {
	
	private Levels speed = Utils.getDefaultSpeed();
	private Controller currentController;
	private final ViewManager viewManager;
	private Optional<Player> player;
	private Optional<List<Block>> tempCustom;
	private Optional<List<Block>> rtCustom;
	
	public ControllerManagerImpl() {
		this.viewManager = new ViewManagerImpl();
		System.out.println("Setto dal controlManager il controller di default");
		this.currentController = FactoryController.createController(Utils.getDefaultController(), this);
		this.currentController.createView();
		this.player = Optional.empty();
		this.tempCustom = Optional.empty();
		this.rtCustom = Optional.empty();
	}
	
	@Override
	public void setController(EnumFactory typeController) {
		System.out.println("-->Cambio controller");
		this.currentController = FactoryController.createController(typeController, this);
		SwingUtilities.invokeLater(() -> {
			this.currentController.createView();
        });
		System.out.println("-->creo view associata");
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
	public void setSpeed(Levels speedLevel) {
		this.speed = speedLevel;
	}

	@Override
	public void setPlayer(Optional<Player> loggedPlayer) {
		System.out.println("[ControllerManager.setPlayer]:"+ loggedPlayer.get().toString());
		this.player = loggedPlayer;
	}

	@Override
	public Optional<Player> getPlayer() {
		return this.player;
	}

//	@Override
//	public void setTempCustom(Block newBlock) {
//		
//		if (this.tempCustom.isEmpty()) {
////			this.tempCustom = Optional.of(new ArrayList<>());
//			tempCustom.get().add(newBlock);
////			this.tempCustom = Optional.of(tempList);
//		}else {
//			this.tempCustom.get().add(newBlock);
//		}
//	}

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
	public void setTempCustom(List<Block> gameStartList) {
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
