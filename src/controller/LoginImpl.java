package controller;

import controllerManager.ControllerManager;
import login.LoginTypes;
import view.View;
import view.ViewLoginImpl;
import view.ViewNewUserLoginImpl;
import view.ViewUserLoginImpl;

public class LoginImpl extends AbstractController implements ControllerLogin {
	
	private View loginView;
	
	public LoginImpl(ControllerManager controllerManager) {
		super(controllerManager);
		this.loginView = new ViewLoginImpl(this);
	}

	@Override
	public void createView() {
		super.updateViewManager(this.loginView);
	}

	@Override
	public void backToMainMenu() {
		super.backToMainMenu();
	}

	@Override
	public void switchView(LoginTypes type) {
		switch(type){
		case OLD: 
			this.loginView = new ViewUserLoginImpl(this);
			break;
		case NEW:
			this.loginView = new ViewNewUserLoginImpl(this);
			break;
		} 
		super.updateViewManager(this.loginView);
	}

}
