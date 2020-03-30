package model;

import java.awt.Color;
import java.util.HashSet;
import java.util.Set;

import pair.Pair;

public class CustomPieceModelImpl implements CostumPieceModel {

private final static Color DEFUALT_COLOR = Color.PINK;
	
	private Color currentColor;
	private Set<Pair<Integer,Integer>> hitSquares;
	
	public CustomPieceModelImpl() {
		this.currentColor = DEFUALT_COLOR;
		this.hitSquares = new HashSet<>();
	}

	@Override
	public Color getCurrentColor() {
		return this.currentColor;
	}

	@Override
	public Set<Pair<Integer, Integer>> getSquares() {
		return this.hitSquares;
	}

	@Override
	public void refresh() {
		this.currentColor = DEFUALT_COLOR;
		this.hitSquares.clear();
	}

	@Override
	public void add(Pair<Integer, Integer> hit) {
		this.hitSquares.add(hit);
	}

	@Override
	public void delete(Pair<Integer, Integer> deleteSquare) {
		this.hitSquares.remove(deleteSquare);
	}

	@Override
	public void setColor(Color newColor) {
		this.currentColor = newColor;
	}

}
