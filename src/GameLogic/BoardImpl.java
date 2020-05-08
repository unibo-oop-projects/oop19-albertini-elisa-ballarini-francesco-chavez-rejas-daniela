package GameLogic;

import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import pair.Pair;

public class BoardImpl implements Board {

	private final Map<Pair<Integer, Integer>, Color> board = new HashMap<>();
	private final Set<Integer> lastLines = new HashSet<>();
	private Game game;

	public BoardImpl(Game game) {
		this.game = game;
	}

	@Override
	public int getColSize() {
		return Board.colLength;
	}

	@Override
	public int getRowSize() {
		return Board.rowLength;
	}

	@Override
	public void placePiece() {
		for (var i : this.game.getCurrent().getPosition()) {
			this.board.put(i, this.game.getCurrent().getColor());
		}
	}

	@Override
	public Map<Pair<Integer, Integer>, Color> getBoard() {
		return this.board;
	}

	@Override
	public void findRowsCompleted() {
		this.lastLines.clear();
		for (Pair<Integer, Integer> i : this.game.getCurrent().getPosition()) {
			int count = 0;
			if (!this.lastLines.contains(i.getX())) {
				for (var blocks : this.board.entrySet()) {
					if (blocks.getKey().getX().equals(i.getX())) {
						count++;
					}
				}
				if (count == Board.rowLength) {
					this.lastLines.add(i.getX());
				}
			}
		}
		this.game.getScore().addPoints(this.lastLines.size());
	}
	
	@Override
	public void cancelCompleteLines() {
		this.cancelGivenLines(this.lastLines);
	}
	
	@Override
	public void cancelGivenLines(Set<Integer> lines) {
		for (Integer line : lines) {
			for (int i = 0; i < Board.rowLength; i++) {
				this.board.remove(new Pair<Integer, Integer>(line, i));
			}
		}
	}

	@Override
	public void updateField() {
		final Map<Pair<Integer, Integer>, Color> update = new HashMap<>();
		int shift = 0;
		for (var block : this.board.entrySet()) {
			shift = 0;
			for (int i : this.lastLines) {
				if (block.getKey().getX() < i) {
					shift++;
				}
			}
			update.put(new Pair<Integer, Integer>(block.getKey().getX() + shift, block.getKey().getY()),
					block.getValue());
		}
		this.board.clear();
		this.board.putAll(update);
		this.lastLines.clear();
	}

	@Override
	public int countEliminatedRows() {
		return this.lastLines.size();
	}

}
