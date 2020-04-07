package GameLogic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import pair.Pair;

//import java.util.stream.Stream;
import java.awt.Color;

public class GameImpl implements Game {

	private final int lineLength = 10;
	private final int colLength = 20;
	private final Map<Pair<Integer, Integer>, Color> board = new HashMap<>();
	private final Set<Integer> lastLines = new HashSet<>();
	private int score = 0;
	private final List<Block> pieceList = new ArrayList<>();
	private int counter = 0;
	private Block current;
	private Block next;
	private Block hold = null;

	public GameImpl() {
		for (var i : Type.values()) {
			if (i != Type.CUSTOM) {
				this.pieceList.add(new BlockImpl(i, Optional.empty(), Optional.empty(), Optional.empty()));
			}
		}
		this.shuffleBlocks();
		// TODO addAll pezzi dani
		this.current = this.clonePiece(this.pieceList.get(this.counter));
		this.counter = this.counter + 1;
		this.next = this.clonePiece(this.pieceList.get(this.counter));
		this.counter = this.counter + 1;
	}

	private Block clonePiece(Block block) {
		Block clone;
		if (block.getType() != Type.CUSTOM) {
			clone = new BlockImpl(block.getType(), Optional.empty(), Optional.empty(), Optional.empty());
		} else {
			clone = new BlockImpl(block.getType(), Optional.of(block.getPiece()), Optional.of(block.getColor()),
					Optional.of(block.getCenter()));
		}
		return clone;
	}

	@Override
	public void hold() {
		if (this.hold.equals(null)) {
			System.out.println("Hai chiamato la hold");
			this.hold = this.clonePiece(this.current);
			this.hold.resetPiece();
			this.nextPiece();
		} else {
			System.out.println("Hai chiamato la hold");
			Block tmp = this.hold;
			this.hold = this.current;
			this.hold.resetPiece();
			this.current = tmp;
		}
	}

	private void nextPiece() {
		this.current = this.next;
		System.out.println("Prendo il pezzo con indice " + this.counter);
		this.next = this.clonePiece(this.pieceList.get(this.counter));
		this.counter = this.counter + 1;
		if (this.counter == (this.pieceList.size())) {
			this.shuffleBlocks();
			this.counter = 0;
		}
	}

//	public void addPiece(Block piece) {
//		this.pieceList.add(piece);
//		this.shuffleBlocks();
//	}

	@Override
	public Block getCurrent() {
		return this.current;
	}

	@Override
	public Block getNext() {
		return this.next;
	}

	private void shuffleBlocks() {
		Collections.shuffle(pieceList);
		this.counter = 0;
		System.out.println("0: " + this.pieceList.get(0).getType() + " 1: " + this.pieceList.get(1).getType() + " 2: "
				+ this.pieceList.get(2).getType() + " 3: " + this.pieceList.get(3).getType() + " 4: "
				+ this.pieceList.get(4).getType() + " 5: " + this.pieceList.get(5).getType() + " 6: "
				+ this.pieceList.get(6).getType());
	}

	@Override
	public boolean isLegalPosition() {
		for (Pair<Integer, Integer> i : this.current.getPiece()) {
			if (this.board.containsKey(i) || i.getX() >= this.colLength || i.getY() < 0
					|| i.getY() >= this.lineLength) {
				return false;
			}
		}
		return true;
	}

	@Override
	public Map<Pair<Integer, Integer>, Color> getBoard() {
		return this.board;
	}

	@Override
	public void placePiece() {
		for (var i : this.current.getPiece()) {
			this.board.put(i, this.current.getColor());
		}
		this.linesCompleted(this.current.getPiece());
		this.nextPiece();
	}

	/*
	 * @Override public void addBlocks() {
	 * this.board.putAll(this.pieceList.get(this.counter).getPiece());
	 * this.linesCompleted(this.pieceList.get(this.counter).getPiece()); if
	 * (this.lastLines.size() > 0) { this.cancelLines(this.lastLines);
	 * this.updateField(); this.score = this.score + this.points(); } }
	 */

	private void linesCompleted(Set<Pair<Integer, Integer>> newBlocks) {
		this.lastLines.clear();
		for (var i : newBlocks) {
			int count = 0;
			for (var blocks : this.board.entrySet()) {
				if (blocks.getKey().getX().equals(i.getX())) {
					count++;
				}
			}
			if (count == this.lineLength) {
				this.lastLines.add(i.getX());
			}
		}
		if (this.lastLines.size() > 0) {
			this.cancelLines();
			this.updateField();
			this.addPoints();
		}
	}

	private void cancelLines() {
		for (var line : this.lastLines) {
			for (int i = 0; i < this.lineLength; i++) {
				this.board.remove(new Pair<Integer, Integer> (i, line));
			}
		}
	}

	private void updateField() {
		final Map<Pair<Integer, Integer>, Color> update = new HashMap<>();
		int shift = 0;
		for (var block : this.board.entrySet()) {
			shift = 0;
			for (int i : this.lastLines) {
				if (block.getKey().getX() > i) {
					shift++;
				}
			}
			update.put(new Pair<Integer, Integer>(block.getKey().getX() - shift, block.getKey().getY()),
					block.getValue());
		}
		this.board.clear();
		this.board.putAll(update);
	}

	private void addPoints() {
		int points = 0;
		for (int i = 0; i < this.lastLines.size(); i++) {
			points += (this.lastLines.size() - i) * 10;
		}
		this.score = this.score + points;
	}

	@Override
	public int getXSize() {
		return this.colLength;
	}

	@Override
	public int getYSize() {
		return this.lineLength;
	}

	@Override
	public int getScore() {
		return this.score;
	}

	@Override
	public boolean isOver() {
		for (var i : this.current.getPiece()) {
			if (this.board.containsKey(i)) {
				return true;
			}
		}
		return false;
	}

}
