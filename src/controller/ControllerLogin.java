package controller;

import java.util.Optional;

import login.LoginTypes;
import login.Player;

public interface ControllerLogin extends Controller {

	void switchView(LoginTypes old);

	void tryLog(String checkUsername, char[] checkPassword);

	void createPlayer(String newName, String password, String newCountry, int age);

	Optional<Player> getPlayer();

	boolean isPlayerPresent();  
}
