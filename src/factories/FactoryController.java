package factories;

import controller.Controller;
import controller.CustomPieceImpl;
import controller.MainMenuImpl;
import controller.SettingsImpl;
import controllerManager.ControllerManager;

public final class FactoryController {

	public static Controller createController(EnumFactory type, ControllerManager manager) {
		Controller chosen;

		switch (type) {

			case MainMenu:
				chosen = new MainMenuImpl(manager);				
				break;
			case Settings:
				chosen = new SettingsImpl(manager);
				break;
			case CustomPiece:
				chosen = new CustomPieceImpl(manager);
				break;
//			case Game:
//				chosen = new GameImpl(); //TODO set the impl of GameController
			default:
				chosen = new MainMenuImpl(manager); 
		}
		return chosen;
	}

}
