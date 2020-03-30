package gameGraphics;

//Special GridPanel used for the grid of the holdbox and preview box
public class BoxPanel extends GridPanel{
	private static final long serialVersionUID = -6147783124978875840L;

	public BoxPanel(int width, int height, int rows, int cols) {
		this.logics = new BoxPanelLogicsImpl(width, height, rows, cols);
	}
}