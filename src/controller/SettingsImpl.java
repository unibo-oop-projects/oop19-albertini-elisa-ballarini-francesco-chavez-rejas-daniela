package controller;

import controllerManager.ControllerManager;
import factories.EnumFactory;
import level.Levels;
import utility.UtilsPlayer;
import view.View;
import view.ViewSettings;
import view.ViewSettingsImpl;

public class SettingsImpl implements ControllerSettings {
	
	private final ViewSettings view;
	private final ControllerManager manager;

	public SettingsImpl(ControllerManager manager) {
//		super(manager);
		this.manager = manager;
		this.view = new ViewSettingsImpl(this);
		this.manager.setView(view);
	}

//	@Override
//	public View createView() {
//		this.view.initView();
//		return this.view;
//	}

//	@Override
//	public void backToMainMenu() {
//		super.backToMainMenu();
//	}

	@Override
	public void chageController(EnumFactory type) {
		this.manager.setController(type);
	}

	@Override
	public void setStartLevel(Levels startLevel) {
		this.manager.setSpeed(startLevel);
	}

	@Override
	public boolean isPlayerPresent() {
		return this.manager.getPlayer().isPresent();
	}

	@Override
	public void setCustomList() {
		if(this.manager.getPlayer().isPresent()){
			if(this.manager.getPlayer().get().getCustomPiece().isPresent()) {
				this.manager.setTempCustom(UtilsPlayer.getBlockList(this.manager.getPlayer().get().getCustomPiece().get().getPieces()));
			}else {
				//TODO show a Jdialog error!!
				System.out.println("no player's pieces present");
			}
		}else {
			if(this.manager.getRtCustom().isPresent()) {
				this.manager.setTempCustom(this.manager.getRtCustom().get());
			}else {
				//TODO show a Jdialog error!!
				System.out.println("no rt pieces present");
			}
		}
	}

	@Override
	public ControllerManager getManager() {
		return this.manager;
	}

}
