package gameGraphics;

import java.awt.Color;
import java.awt.Graphics;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import pair.Pair;

public class TetrisPanelLogicsImpl extends BoxPanelLogicsImpl implements TetrisPanelLogics {
	private Set<Pair<Integer,Integer>> coordinatesToErase = new HashSet<>();
	private Color colorToErase;
	
	public TetrisPanelLogicsImpl( int width, int height, int rows, int cols) {
		super(width, height, rows, cols);

		this.colorToErase=null;		//If it's null it means there's no block falling down
	}

	@Override
	public void drawFromMap(Map<Pair<Integer, Integer>, Color> drawGrid, Graphics g) {
		for (int i=0;i<this.rows;i++) {		//First, clears everything
			for (int j=0;j<this.cols;j++) {
				this.unfillBlock(j, i, g);
			}
		}
		for (Pair<Integer,Integer> coordinate : drawGrid.keySet()) {		//Second, fills only the block in the map
			this.fillBlock(coordinate.getX(), coordinate.getY(), drawGrid.get(coordinate), g);
		}
	}

	@Override
	public void drawBlock(Set<Pair<Integer, Integer>> coordinates, Color c, Graphics g) {
		//First, it erases the previous block
		this.erase(g);		
		
		//Second, it draws the block
		for (Pair<Integer,Integer> coordinate : coordinates) {
			this.fillBlock(coordinate.getX(), coordinate.getY(), c, g);
		}
		
		//Third, it updates the coordinates to delete in the next step
		this.coordinatesToErase=coordinates;
		this.colorToErase=c;
		//TODO: Check when the Block ends its run to set this.colorToErase to null
	}

	@Override
	public void erase(Graphics g) {
		if (this.colorToErase!=null) {		//If colorToErase is null, there isn't a current block to erase
			for (Pair<Integer,Integer> coordinate : this.coordinatesToErase) {
				this.fillBlock(coordinate.getX(), coordinate.getY(), this.colorToErase, g);
			}
		}
	}
}
