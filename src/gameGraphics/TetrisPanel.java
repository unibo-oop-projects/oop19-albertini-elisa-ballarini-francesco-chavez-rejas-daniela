package gameGraphics;

import java.awt.Graphics;
import javax.swing.JPanel;

//Special GridPanel used for the main game grid
public class TetrisPanel extends JPanel {
	private static final long serialVersionUID = 8660098482297818678L;
	private TetrisPanelLogics logics;
	
	public TetrisPanel(int width, int height, int rows, int cols) {
		this.logics = new TetrisPanelLogicsImpl(width, height, rows, cols); 
	}
	
	public void paint(Graphics g) {			//Creates all the lines
    	super.paint(g);
    	this.logics.paintLines(g);
	}
	
	public GridPanelLogics getLogics() {
		return this.logics;
	}
	
	public void setLogics(TetrisPanelLogics logics) {
		this.logics=logics;
	}
}