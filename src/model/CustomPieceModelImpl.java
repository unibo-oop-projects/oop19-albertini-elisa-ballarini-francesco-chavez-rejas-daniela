package model;

import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;


import GameLogic.Block;
import GameLogic.BlockImpl;
import GameLogic.Type;
import login.Custom;
import login.CustomImpl;
import login.CustomPieces;
import login.CustomPiecesImpl;
import login.Player;
import pair.Pair;
import utility.UtilsCustom;
import utility.UtilsPlayer;

public class CustomPieceModelImpl implements CostumPieceModel {

	private final static Color DEFUALT_COLOR = Color.PINK;

	private Color currentColor;
	private Set<Pair<Integer, Integer>> hitSquares;
//	private boolean unique = false;

	public CustomPieceModelImpl() {
		this.currentColor = DEFUALT_COLOR;
		this.hitSquares = new LinkedHashSet<>();
	}

	@Override
	public Color getCurrentColor() {
		return this.currentColor;
	}

	@Override
	public Set<Pair<Integer, Integer>> getHitSquares() {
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
		// TODO CONTROLL UNIQUE IN CUSTOM FILE
		try {
			if (UtilsCustom.lenghtOFCustomFile() == 0) {
				return true;
			} else {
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
		return true; // TODO CHECK THE RETURN STATEMENT
	}

	private Pair<Integer,Integer> getCenter(Set<Pair<Integer,Integer>> fixedCoords){
		final int xCenter;
		final int yCenter;
		final List<Integer> listX;
		final List<Integer> listY;

		listX = fixedCoords.stream().map(pair -> pair.getX()).sorted().collect(Collectors.toList());
		xCenter = listX.get(0) + listX.get(listX.size() - 1) / 2;
		listY = fixedCoords.stream().map(pair -> pair.getY()).sorted().collect(Collectors.toList());
		yCenter = listY.get(0) + listY.get(listY.size() - 1) / 2;
		
		return new Pair<>(xCenter, yCenter);
	}
	
	private Block getBlockCostumPiece() {
		Block customBlock;
		Set<Pair<Integer, Integer>> fixedCoordinates = new HashSet<>();

		
		final int minX = this.hitSquares.stream().map(x -> x.getX()).min(Comparator.naturalOrder()).get();
		final int minY = this.hitSquares.stream().map(x -> x.getY()).min(Comparator.naturalOrder()).get();
		
		if (minX > 0 || minY > 0) {
			final List<Pair<Integer,Integer>> tempList = new ArrayList<>();
			this.hitSquares.forEach(e -> tempList.add(new Pair<Integer, Integer>(e.getX() - minX, e.getY() - minY)));
			fixedCoordinates = tempList.stream().collect(Collectors.toSet());
			
		}else {
			fixedCoordinates = this.hitSquares;
		}
		customBlock = new BlockImpl(Type.CUSTOM, Optional.of(fixedCoordinates), Optional.of(this.currentColor),
				Optional.of(this.getCenter(fixedCoordinates)));

		return customBlock;
	}

	@Override
	public void saveTempPiece(Optional<List<Block>> tempList) {
		tempList.get().add(getBlockCostumPiece());
	}

	@Override
	public void savePlayerPiece(Player player) {
//		player.addCustomPiece(this.getCustom()); //TODO Commented line
//		player.writeOnFile();
		
		/**Version of two JSON files per Player**/
		
		/*final CustomPieces temp;
		
		if(UtilsPlayer.isFilePresent(UtilsPlayer.getCustomFolder(), UtilsPlayer.getJSONPlayerFile(player.getName()))) {
			temp = UtilsPlayer.readCustomFromJSON(player.getName());
			temp.addPiece(getCustom());
		}else {
			temp = new CustomPiecesImpl(List.of(this.getCustom()));
		}
		UtilsPlayer.writeCustomJSON(player, temp);*/
		
		/**Version of 1 file per Player with list<Custom> in it**/
		
		CustomPieces tempPieces;
		
		if(player.getCustomPiece().isEmpty()) {
			tempPieces = new CustomPiecesImpl(Arrays.asList(this.getCustom()));
		}else {
			tempPieces = player.getCustomPiece().get();
			tempPieces.addPiece(this.getCustom());
		}
		player.setCustomPiece(Optional.of(tempPieces));
		UtilsPlayer.writeJSON(player);

	}

	private Custom getCustom() {
		
		Set<Pair<Integer, Integer>> fixedCoordinates = new HashSet<>();

		
		final int minX = this.hitSquares.stream().map(x -> x.getX()).min(Comparator.naturalOrder()).get();
		final int minY = this.hitSquares.stream().map(x -> x.getY()).min(Comparator.naturalOrder()).get();
		
		if (minX > 0 || minY > 0) {
			final List<Pair<Integer,Integer>> tempList = new ArrayList<>();
			this.hitSquares.forEach(e -> tempList.add(new Pair<Integer, Integer>(e.getX() - minX, e.getY() - minY)));
			fixedCoordinates = tempList.stream().collect(Collectors.toSet());
			
		}else {
			fixedCoordinates = this.hitSquares;
		}
		return new CustomImpl(this.currentColor, fixedCoordinates.stream().collect(Collectors.toList()) ,this.getCenter(fixedCoordinates));
		
	}


	@Override
	public void setHitSquares(Set<Pair<Integer, Integer>> hitSquares) {
		this.hitSquares = hitSquares;
	}
	
	
	@Override
	public String toString() {
		return "CustomPiece [color = " + this.currentColor.getRGB() + ", coordinates = " + this.hitSquares + "]";
	}

}
