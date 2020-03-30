package gameGraphics;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Set;
import pair.Pair;

public class BoxPanelLogicsImpl extends GridPanelLogicsImpl implements BoxPanelLogics {

	public BoxPanelLogicsImpl(int width, int height, int rows, int cols) {
		super(width, height, rows, cols);

		//Makes width and height slightly lower
		this.width=(this.width-(this.width/10));
		this.height=(this.height-(this.height/10));
		this.cancelProtrusion();

	    this.boxHeight = this.height / this.rows;
	    this.boxWidth = this.width / this.cols;
	}

	@Override
	public void deletePiece(Graphics g) {
		for(int i=0;i<this.rows;i++) {
			for(int j=0;j<this.cols;j++) {
				this.unfillBlock(j, i, g);
			}
		}
	}

	@Override
	public void drawPiece(Set<Pair<Integer, Integer>> coordinates, Color c, Graphics g) {
		//First, it deletes the current piece
		this.deletePiece(g);
		
		//Second, it draws the piece
		for (Pair<Integer,Integer> coordinate : coordinates) {
			this.fillBlock(coordinate.getX(), coordinate.getY(), c, g);
		}

		//TODO: Check that the coordinates given matches the size of the holdbox
		//TODO: Center the drawn Piece
	}
}
