package gameGraphics;

import java.awt.Color;
import java.awt.Graphics;

public class GridPanelLogicsImpl implements GridPanelLogics {
	int height, width;
	int rows, cols;
	int boxHeight, boxWidth;
	
	public GridPanelLogicsImpl(int width, int height, int rows, int cols) {
		this.width=width;
		this.height=height;
		this.rows=rows;
	    this.cols=cols;
	    this.boxHeight = this.height / this.rows;
	    this.boxWidth = this.width / this.cols; 
	    
	    this.cancelProtrusion();
	}
	
	@Override
	public void cancelProtrusion() {
		while (this.width%this.cols!=0) {
			this.width=this.width-1;
		}
		while (this.height%this.rows!=0) {
			this.height=this.height-1;
		}
	}

	@Override
	public void fillBlock(int x, int y,Color color, Graphics g) {
		g.setColor(color);
		g.fillRect(
				(y)*this.boxWidth+1, 	//+1 and -1 are used to avoid coloring the lines
				(x)*this.boxHeight+1, 
				this.boxWidth-1, 
				this.boxHeight-1);
	}

	@Override
	public void unfillBlock(int x, int y, Graphics g) {
		g.clearRect(
				(y)*this.boxWidth+1, 
				(x)*this.boxHeight+1, 
				this.boxWidth-1, 
				this.boxHeight-1);
	}

	@Override
	public void paintLines(Graphics g) {		
		for (int i = 0; i <= this.rows; i++) {		//Draws the game rows
  	      //draw horizontal line from (0, i*rowHeight) to the opposite side (gameWidth, i*rowHeight)
  	      g.drawLine(0, i * this.boxHeight, this.width, i * this.boxHeight);	
	  	}
	  	    
  	    for (int i = 0; i <= this.cols; i++) {		//Draws the game columns
  	      //draw vertical line from (i*rowWidth, 0) to the opposite side (i*rowWidth, gameHeight)
  	      g.drawLine(i * this.boxWidth, 0, i * this.boxWidth, this.height);
		}
	}

}
