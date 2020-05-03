package controller;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Optional;

import controllerManager.ControllerManager;
import login.LoginTypes;
import login.Player;
import login.PlayerImpl;
import utility.UtilsPassword;
import utility.UtilsPlayer;
import view.View;
import view.ViewLoginImpl;
import view.ViewNewUserLoginImpl;
import view.ViewUserLoginImpl;

public class LoginImpl implements ControllerLogin {
	
	private View loginView;
	private final ControllerManager manager;
	
	public LoginImpl(ControllerManager controllerManager) {
		this.loginView = new ViewLoginImpl(this);
		this.manager = controllerManager;
		this.manager.setView(loginView);
	}

//	@Override
//	public View createView() {
//		return this.loginView;
//	}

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
		//TODO Check if reference of dimension is correct (focus on switch the two lines behind maybe)
		this.manager.setView(this.loginView);
//		this.loginView.initView();

	}

	@Override
	public void tryLog(String checkUsername, String checkPassword) {
		System.out.println("[LogImpl] chiamo tryLog");
		if(UtilsPlayer.isPlayerInDatabes(checkUsername)) {
			final Player checkPlayer = UtilsPlayer.readPlayerFromJSON(checkUsername);
			try {
				if(UtilsPassword.authenticate(checkPassword.toString(), checkPlayer.getEncryptedPassword(), checkPlayer.getSalt())) {
					this.manager.setPlayer(Optional.of(checkPlayer));
					this.backToMenu();
				}
			} catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
				System.out.println("[LoginImpl] Fail UtilsPassword.authenticate() method");
				e.printStackTrace();
			}
		}
	}

	@Override
	public void createPlayer(String newName,String password, String newCountry, int age) throws IllegalStateException {
		if(UtilsPlayer.isPlayerInDatabes(newName)) {
			throw new IllegalStateException();
		}else if(age <= 0){
			throw new IllegalArgumentException();
		}else {
			final Player newPlayer = new PlayerImpl(newName, password, newCountry, age);
			newPlayer.writeOnFile();
			this.manager.setPlayer(Optional.of(newPlayer));
		}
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