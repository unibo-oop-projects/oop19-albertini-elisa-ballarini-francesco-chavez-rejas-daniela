package controller;

import java.util.Optional;

import controllerManager.ControllerManager;
import login.Player;
import view.ViewProfileImpl;
import view.View;

public class ProfileImpl implements ControllerProfile {
	
	private final View viewProfile;
	private final ControllerManager manager;
	private final Player currentPlayer;

	public ProfileImpl(ControllerManager manager) {
//		super(manager);
		this.manager = manager;
		this.currentPlayer = this.manager.getPlayer().get();
		this.viewProfile = new ViewProfileImpl(this);
		this.manager.setView(viewProfile);
	}

//	@Override
//	public View createView() {
//		this.viewProfile.initView();
//		return this.viewProfile;
//	}

//	@Override
//	public void backToMainMenu() {
//		super.backToMainMenu();
//	}

	@Override
	public Player getPlayer() {
		return this.currentPlayer;
	}

	@Override
	public void saveChanges(String newCountry, int newAge) throws IllegalArgumentException {
		if(newCountry.isBlank() || newAge < 0 ) {
			throw new IllegalArgumentException();
		}else {
			if(!this.currentPlayer.getCountry().equals(newCountry) || this.currentPlayer.getAge() != newAge ) {
				this.currentPlayer.setCountry(newCountry);
				this.currentPlayer.setAge(newAge);
				this.currentPlayer.writeOnFile();
				System.out.println("[ProfileImpl] sovrascritto player");
			}
		}
	}

	@Override
	public void logout() {
		this.manager.setPlayer(Optional.empty());
		this.backToMenu();
	}

	@Override
	public ControllerManager getManager() {
		return this.manager;
	}

}
