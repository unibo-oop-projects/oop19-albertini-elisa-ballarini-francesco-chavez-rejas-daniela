package factories;

import controller.Controller;
import controller.CustomPieceImpl;
import controller.MainMenuImpl;
import controller.SettingsImpl;

public final class FactoryController {

	public static Controller createController(EnumFactory type) {
		Controller chosen;

		switch (type) {

			case MainMenu:
				chosen = new MainMenuImpl();
			case Settings:
				chosen = new SettingsImpl();
			case CustomPiece:
				chosen = new CustomPieceImpl();
//			case Game:
//				chosen = new GameImpl(); //TODO set the impl of GameController
			default:
				chosen = new MainMenuImpl(); 
		}

		return chosen;
	}

}
