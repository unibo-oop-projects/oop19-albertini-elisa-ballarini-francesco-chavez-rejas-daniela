package controller;

import controllerManager.ControllerManager;
import utility.Utils;
import view.View;

public abstract class AbstractController implements Controller{
	
	//TODO private or protected? I need to see this on subclasses?
	private final ControllerManager controllerManager;
	
	public AbstractController(final ControllerManager controllerManager) {
		this.controllerManager = controllerManager;
	}

	protected void updateViewManager(final View switchView) {
		this.controllerManager.setView(switchView);
	}

	@Override
	public void backToMainMenu() {
		this.controllerManager.setController(Utils.getDefaultController());
	}
}
