package controller;

import java.util.Optional;

import controllerManager.ControllerManager;
import login.LoginTypes;
import login.Player;
import login.PlayerImpl;
import view.View;
import view.ViewLoginImpl;
import view.ViewNewUserLoginImpl;
import view.ViewUserLoginImpl;

public class LoginImpl extends AbstractController implements ControllerLogin {
	
	private View loginView;
	private final ControllerManager manager;
	
	public LoginImpl(ControllerManager controllerManager) {
		super(controllerManager);
		this.loginView = new ViewLoginImpl(this);
		this.manager = controllerManager;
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
		case GENERAL:
			this.loginView = new ViewLoginImpl(this);
		}
		super.updateViewManager(this.loginView);
	}

	@Override
	public void tryLog(String checkUsername, char[] checkPassword) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void createPlayer(String newName,String password, String newCountry, int age) {
		final Player newPlayer = new PlayerImpl(newName, password, newCountry, age);
		newPlayer.writeOnFile();
		this.manager.setPlayer(Optional.of(newPlayer));
	}

	@Override
	public Optional<Player> getPlayer() {
		return this.manager.getPlayer();
	}

	@Override
	public boolean isPlayerPresent() {
		return this.manager.getPlayer().isPresent();
	}

}