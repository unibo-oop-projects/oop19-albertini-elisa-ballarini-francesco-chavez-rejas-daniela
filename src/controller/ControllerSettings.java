package controller;

import factories.EnumFactory;
import level.Levels;

public interface ControllerSettings extends Controller {
	
	void chageController (EnumFactory type);
	
	void setStartLevel(Levels startLevel);

	boolean isPlayerPresent();

	void setCustomList();

}
