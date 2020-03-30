package gameGraphics;

//Special GridPanel used for the main game grid
public class TetrisPanel extends GridPanel {
	private static final long serialVersionUID = 8660098482297818678L;
	
	public TetrisPanel(int width, int height, int rows, int cols) {
		this.logics = new TetrisPanelLogicsImpl(width, height, rows, cols);
	}
}