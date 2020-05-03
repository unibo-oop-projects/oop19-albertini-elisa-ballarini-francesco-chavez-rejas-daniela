package controller;

import java.util.Optional;

import controllerManager.ControllerManager;
import factories.EnumFactory;
import login.Player;
import view.View;
import view.ViewMainMenu;
import view.ViewMainMenuImpl;

public class MainMenuImpl implements ControllerMainMenu {
	
	private ViewMainMenu view;
	private ControllerManager manager;
	
	public MainMenuImpl(ControllerManager controllerManager) {
		this.manager = controllerManager;
		this.view = new ViewMainMenuImpl(this);
		this.manager.setView(view);
	}
	
//	@Override
//	public View createView() {
////		this.view.initView();
//		return this.view;
//	}

	@Override
	public void changeController(EnumFactory typeController) {
		this.manager.setController(typeController);
	}

	@Override
	public Optional<Player> getPlayer() {
		return this.manager.getPlayer();
	}

	@Override
	public ControllerManager getManager() {
		return this.manager;
	}

}
