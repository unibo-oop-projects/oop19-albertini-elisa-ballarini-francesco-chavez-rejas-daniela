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
	private Block hold;
	private boolean isHoldVoid = true;
	private boolean isHoldable = true;
	private boolean isOver = false;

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

	public void setBoard(Map<Pair<Integer, Integer>, Color> field) {
		this.board.putAll(field);
		System.out.println(this.board);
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
		if (this.isHoldVoid) {
			this.hold = this.clonePiece(this.current);
			this.hold.startingPosition();
			this.nextPiece();
			this.isHoldVoid = false;
		} else if (this.isHoldable) {			
			Block tmp = this.clonePiece(this.hold);
			this.hold = this.clonePiece(this.current);
			this.hold.startingPosition();
			this.current = this.clonePiece(tmp);
		}
		this.isHoldable = false;
	}

	private void nextPiece() {
		this.current = this.next;
		if (!this.isLegalPosition()) {
			this.isOver = true;
			this.current = null;
		}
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
		this.isHoldable = true;
		this.linesCompleted(this.current.getPiece());
		this.current = null;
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
			if (!this.lastLines.contains(i.getX())) {
				for (var blocks : this.board.entrySet()) {
					if (blocks.getKey().getX().equals(i.getX())) {
						count++;
					}
				}
				if (count == this.lineLength) {
					this.lastLines.add(i.getX());
					System.out.println("Ho completato la riga numero " + this.lastLines);
				}
			}
		}
		if (this.lastLines.size() > 0) {
			this.cancelLines();
			this.updateField();
			this.addPoints();
		}
	}

	private void cancelLines() {
		for (Integer line : this.lastLines) {
			for (int i = 0; i < this.lineLength; i++) {
				this.board.remove(new Pair<Integer, Integer>(line, i));
			}
		}
	}

	private void updateField() {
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
//		System.out.println("isOver vale " + this.isOver);
		return this.isOver;
	}

}
