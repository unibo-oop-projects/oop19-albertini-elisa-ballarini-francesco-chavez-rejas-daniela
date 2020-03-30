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
	
	public void paint(Graphics g) {			//Creates all the lines
    	super.paint(g);
    	this.logics.paintLines(g);
	}
	
	public GridPanelLogics getLogics() {
		return this.logics;
	}
	
	public void setLogics(BoxPanelLogics logics) {
		this.logics=logics;
	}
}