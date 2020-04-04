package model;

import java.awt.Color;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import GameLogic.Block;
import GameLogic.BlockImpl;
import GameLogic.Type;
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

	@Override
	public void savePiece() {
		System.out.println("SavedPiece");
	}

	@Override
	public Block getBlockCostumPiece() {
		int xCenter;
		int yCenter;
		Pair<Integer, Integer> center;
		Block customBlock;
		
		List<Integer> listX = this.hitSquares.stream().map(pair -> pair.getX()).sorted().collect(Collectors.toList());
		xCenter = listX.get(0) + listX.get(listX.size() - 1) / 2;
		List<Integer> listY = this.hitSquares.stream().map(pair -> pair.getY()).sorted().collect(Collectors.toList());
		yCenter = listY.get(0) + listY.get(listY.size() - 1) / 2;
		center = new Pair<>(xCenter, yCenter);
		customBlock = new BlockImpl(Type.CUSTOM, Optional.of(this.hitSquares), Optional.of(this.currentColor),
				Optional.of(center));

		return customBlock;
	}

}
