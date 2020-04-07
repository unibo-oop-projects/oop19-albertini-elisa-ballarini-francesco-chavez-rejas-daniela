package controller;

import controllerManager.ControllerManager;
import factories.EnumFactory;
import view.ViewMainMenu;
import view.ViewMainMenuImpl;

public class MainMenuImpl extends AbstractController implements ControllerMainMenu {
	
	private ViewMainMenu view;
	private ControllerManager manager;
	
	public MainMenuImpl(ControllerManager controllerManager) {
		super(controllerManager);
		this.manager = controllerManager;
		this.view = new ViewMainMenuImpl(this);
	}
	
	@Override
	public void createView() {
		super.updateViewManager(this.view);
	}

//	@Override
//	public void backToMainMenu() {
//		
//	}

	@Override
	public void changeController(EnumFactory typeController) {
		this.manager.setController(typeController);
	}

}
