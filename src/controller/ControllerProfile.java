package controller;

import login.Player;

public interface ControllerProfile extends Controller {

	Player getPlayer();

	void saveChanges(String newCountry, int newAge) throws IllegalArgumentException;

	void logout();

}
