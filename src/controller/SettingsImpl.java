package controller;

import controllerManager.ControllerManager;
import factories.EnumFactory;
import utility.Utils;
import view.ViewSettings;
import view.ViewSettingsImpl;

public class SettingsImpl extends AbstractController implements ControllerSettings {
	
	private final ViewSettings view;
	private final ControllerManager manager;

	public SettingsImpl(ControllerManager manager) {
		super(manager);
		this.manager = manager;
		this.view = new ViewSettingsImpl(this);
		Utils.setStartSpeed(Utils.getDefaultSpeed());
	}

	@Override
	public void createView() {
		super.updateViewManager(this.view);
	}

	@Override
	public void backToMainMenu() {
		super.backToMainMenu();
	}

	@Override
	public void chageController(EnumFactory type) {
		this.manager.setController(type);
	}

}
