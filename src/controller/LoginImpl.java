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
	public void tryLog(String checkUsername, String checkPassword) {
		System.out.println("[LogImpl] chiamo tryLog");
		if(UtilsPlayer.isPlayerInDatabes(checkUsername)) {
			final Player checkPlayer = UtilsPlayer.readPlayerFromJSON(checkUsername);
			try {
				if(UtilsPassword.authenticate(checkPassword.toString(), checkPlayer.getEncryptedPassword(), checkPlayer.getSalt())) {
					this.manager.setPlayer(Optional.of(checkPlayer));
					System.out.println("[LoginImpl]: Logged");
					this.loginView.backMainMenu();
				}else {
					System.out.println("password sbagliata");
				}
			} catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
				// TODO Auto-generated catch block
				System.out.println("[LoginImpl] Fail UtilsPassword.authenticate() method");
				e.printStackTrace();
			}
		}
	}

	@Override
	public void createPlayer(String newName,String password, String newCountry, int age) throws IllegalStateException {
		if(UtilsPlayer.isPlayerInDatabes(newName)) {
			throw new IllegalStateException();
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

}