package GameLogic;

import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import pair.Pair;

public class BoardImpl implements Board {

	private final int colLength;
	private final int rowLength;
	private final Map<Pair<Integer, Integer>, Color> board = new HashMap<>();
	private final Set<Integer> lastLines = new HashSet<>();
	private Game game;

	public BoardImpl(int x, int y, Game game) {
		this.colLength = x;
		this.rowLength = y;
		this.game = game;
	}

	@Override
	public int getColSize() {
		return this.colLength;
	}

	@Override
	public int getRowSize() {
		return this.rowLength;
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
				if (count == this.rowLength) {
					this.lastLines.add(i.getX());
				}
			}
		}
	}

	@Override
	public void cancelLines() {
		for (Integer line : this.lastLines) {
			for (int i = 0; i < this.rowLength; i++) {
				this.board.remove(new Pair<Integer, Integer>(line, i));
			}
		}
	}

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
	}

	@Override
	public int countEliminatedRows() {
		return this.lastLines.size();
	}

}
