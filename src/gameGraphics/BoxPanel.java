package gameGraphics;

import java.awt.Graphics;
import javax.swing.JPanel;

//Special GridPanel used for the grid of the holdbox and preview box
public class BoxPanel extends JPanel{
	private static final long serialVersionUID = 6793749186342883858L;
	private BoxPanelLogics logics;
	
	public BoxPanel(int width, int height, int rows, int cols) {
		this.logics = new BoxPanelLogicsImpl(width, height, rows, cols);
	}
	
	@Override
	public void paintComponent(Graphics g) {			//Paint Method that gets called with repaint()
    	super.paintComponent(g);
    	
    	this.logics.paintLines(g); 
    	this.logics.drawPiece(g);
	}
	
	public BoxPanelLogics getLogics() {
		return this.logics;
	}
	
	public void setLogics(BoxPanelLogics logics) {
		this.logics=logics;
	}
}