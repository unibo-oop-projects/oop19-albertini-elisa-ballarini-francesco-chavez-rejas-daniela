package controller;

import login.LoginTypes;

public interface ControllerLogin extends Controller {

	void switchView(LoginTypes old);

	void tryLog(String checkUsername, char[] checkPassword);

	void createPlayer(String newName, String newCountry, int age);  
}
