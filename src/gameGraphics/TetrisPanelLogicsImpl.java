package gameGraphics;

import java.awt.Color;
import java.awt.Graphics;
import java.util.HashMap;
import java.util.Map;
import pair.Pair;

public class TetrisPanelLogicsImpl extends BoxPanelLogicsImpl implements TetrisPanelLogics {
	private Map<Pair<Integer,Integer>,Color> board;
	
	public TetrisPanelLogicsImpl( int width, int height, int rows, int cols) {
		super(width, height, rows, cols);

		this.board=new HashMap<Pair<Integer,Integer>,Color>();
	}

	@Override
	public void drawBoard(Graphics g) {
		for (Pair<Integer,Integer> coordinate : this.getBoard().keySet()) {	
			this.fillBlock(coordinate.getX(), coordinate.getY(), this.getBoard().get(coordinate), g);
		}
	}

	@Override
	public void drawPiece(Graphics g) {		
		super.drawPiece(g);
		
		//TODO: Check when the Block ends its run to set this.color to null
	}

	@Override
	public Map<Pair<Integer, Integer>, Color> getBoard() {
		return this.board;
	}

	@Override
	public void setBoard(Map<Pair<Integer, Integer>, Color> board) {
		this.board=board;
	}
}
