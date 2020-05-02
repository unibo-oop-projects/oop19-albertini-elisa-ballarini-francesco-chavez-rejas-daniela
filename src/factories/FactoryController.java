package factories;

import controller.Controller;
import controller.CustomPieceImpl;
import controller.LoginImpl;
import controller.MainMenuImpl;
import controller.ProfileImpl;
import controller.SettingsImpl;
import controllerManager.ControllerManager;
import playController.PlayControllerImpl;

public final class FactoryController {

	public static Controller createController(EnumFactory type, ControllerManager manager) {
		
		Controller chosen;

		switch (type) {

			case MENU:
				chosen = new MainMenuImpl(manager);				
				break;
			case SETTINGS:
				chosen = new SettingsImpl(manager);
				break;
			case CUSTOM:
				chosen = new CustomPieceImpl(manager);
				break;
			case GAME:
				chosen = new PlayControllerImpl(manager);
				break;
			case LOGIN:
				chosen = new LoginImpl(manager);
				break;
			case PROFILE:
				chosen = new ProfileImpl(manager);
				break;
			default:
				chosen = new MainMenuImpl(manager); 
				break;
		}
		return chosen;
	}

}
