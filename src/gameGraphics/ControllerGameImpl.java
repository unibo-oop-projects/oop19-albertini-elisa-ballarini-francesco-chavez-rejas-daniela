package gameGraphics;

public class ControllerGameImpl implements ControllerGame {
	private ViewGame myView;
	
	@Override
	public void createView() {
		this.myView = new ViewGameImpl();
		this.myView.createGUI();
	}

	@Override
	public void backToMainMenu() {
		// TODO Auto-generated method stub
	}

	@Override
	public ViewGame getView() {
		return this.myView;
	}
}
