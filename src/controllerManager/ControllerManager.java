package controllerManager;

import java.io.File;

import factories.EnumFactory;
import view.View;

public interface ControllerManager {
	
	void setController(EnumFactory switchController);
	
	void setView(View view);
	
	int getSpeed();
	
	void setSpeed(int speed);
	
	File getFileCustomPiece();
	
}
