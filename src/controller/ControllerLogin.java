package controller;

import java.util.Optional;

import login.LoginTypes;
import login.Player;

public interface ControllerLogin extends Controller {

	void switchView(LoginTypes old);

	void tryLog(String checkUsername, String checkPassword);

	void createPlayer(String newName, String password, String newCountry, int age) throws IllegalStateException;

	Optional<Player> getPlayer(); 
}
