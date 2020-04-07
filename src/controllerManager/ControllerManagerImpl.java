package controllerManager;

import javax.swing.SwingUtilities;

import controller.Controller;
import factories.EnumFactory;
import factories.FactoryController;
import utility.Utils;
import view.View;
import viewManager.ViewManager;
import viewManager.ViewManagerImpl;

public class ControllerManagerImpl implements ControllerManager {
	
	private int speed = Utils.defaultSpeed();
	private Controller currentController;
	private ViewManager viewManager;
	
	public ControllerManagerImpl() {
		this.viewManager = new ViewManagerImpl();
		System.out.println("Setto dal controlManager il controller di default");
		this.currentController = FactoryController.createController(Utils.getDefaultController(), this);
		this.currentController.createView();
	}
	
	@Override
	public void setController(EnumFactory typeController) {
		System.out.println("-->Cambio controller");
		this.currentController = FactoryController.createController(typeController, this);
		SwingUtilities.invokeLater(() -> {
			this.currentController.createView();
        });
		System.out.println("-->creo view associata");
	}

	@Override
	public void setView(final View view) {
		this.viewManager.setView(view);
	}
	
	@Override
	public int getSpeed() {
		return speed;
	}

	@Override
	public void setSpeed(int speed) {
		this.speed = speed;
	}
}
