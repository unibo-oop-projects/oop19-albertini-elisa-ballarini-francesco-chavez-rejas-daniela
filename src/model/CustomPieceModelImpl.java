package model;

import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import GameLogic.Block;
import GameLogic.BlockImpl;
import GameLogic.Type;
import pair.Pair;
import utility.UtilsCustom;

public class CustomPieceModelImpl implements CostumPieceModel {

private final static Color DEFUALT_COLOR = Color.PINK;
	
	private Color currentColor;
	private Set<Pair<Integer,Integer>> hitSquares;
//	private boolean unique = false;
	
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

		try {
			List<Block> tempList = new ArrayList<>();
			if (UtilsCustom.lenghtOFCustomFile() == 0) {
				tempList.add(this.getBlockCostumPiece());
				UtilsCustom.writeOnFile(tempList);
				System.out.println("Saved one Piece");
			} else {
				tempList = UtilsCustom.readFromFile();
//				if (!this.isPresentInCustomFile()) {
					tempList.add(getBlockCostumPiece());
//				}
				UtilsCustom.writeOnFile(tempList);
				System.out.println("Saved new list Piece");
			}
		} catch (Exception e2) {
			// TODO
			System.out.println("exception in CustomPieceModelImpl --> savePiece()");
		}
	}
	
	@Override
	public boolean isUnique() { 
		//TODO CONTROLL UNIQUE IN CUSTOM FILE
		try {
			if(UtilsCustom.lenghtOFCustomFile() == 0) {
				return true;
			}else {
//				boolean duplicate = true;
//				@SuppressWarnings("unchecked")
//				Set<Pair<Integer, Integer>> tempSet  = (Set<Pair<Integer, Integer>>) UtilsCustom.readFromFile().stream()
//														.map(block -> block.getCoordinates())
//														.filter(coordinates -> coordinates.equals(this.hitSquares));
////														.collect(Collectors.toSet());
//				duplicate  = UtilsCustom.readFromFile().stream().map(block -> block.).anyMatch(set -> set.equals(this.hitSquares));

				
				return UtilsCustom.readFromFile().contains(this.getBlockCostumPiece());
			}
		} catch (ClassNotFoundException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("CustomPieceControllerImpl --> isUnique(): ha saltato il controllo");
		return true; //TODO CHECK THE RETURN STATEMENT
	}
	
//	private boolean isPresentInCustomFile() {
//		try {
//			return UtilsCustom.readFromFile().contains(this.getBlockCostumPiece());
//		} catch (ClassNotFoundException | IOException e) {
//			// TODO Auto-generated catch block
//			System.out.println("exception in CustomPieceModelImpl --> isPresent()");
//			e.printStackTrace();
//			return false;
//		}
//	}

	private Block getBlockCostumPiece() {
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
