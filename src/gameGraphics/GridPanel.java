package gameGraphics;

import java.awt.*;
import javax.swing.*;

//Grid for the pieces to be drawn in it
public class GridPanel extends JPanel {
	private static final long serialVersionUID = 7114066347061701832L;
	public GridPanelLogics logics;
	
	public void paint(Graphics g) {			//Creates all the lines
    	super.paint(g);
    	this.logics.paintLines(g);
	}
}