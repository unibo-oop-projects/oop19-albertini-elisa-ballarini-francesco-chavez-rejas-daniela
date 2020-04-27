package model;

import java.awt.Color;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import GameLogic.Block;
import login.Player;
import pair.Pair;

public interface CostumPieceModel {

	/**
	 * @param hit: the coordinates, as a Pair, to add at the list of the squares hit by the user.
	 */
	void add(Pair<Integer, Integer> hit);

	/**
	 * Method //TODO Explain in a better way
	 * @param deleteSquare: the coordinates, as a Pair, to remove by the list of squares hit by the user.
	 */
	void delete(Pair<Integer, Integer> deleteSquare);

	/**
	 * @param newColor: the new color of the squares, it replaces the old one.
	 */
	void setColor(Color newColor);

	/**
	 * @return the current color of the squares.
	 */
	Color getCurrentColor();

	/**
	 * @return the set of coordinates of the squares hit by the user.
	 */
	Set<Pair<Integer, Integer>> getHitSquares();
	
	void setHitSquares(Set<Pair<Integer,Integer>> hitSquares);

	/**
	 * Method that sets to the default value all the parameters.
	 */
	void refresh();
	
	/**
	 * Method that create a Block object 
	 * {@inheritDoc} //TODO put the Block JavaDoc to explain it better 
	 * from current parameters of the class and saves it in a file.
	 */
	void savePiece();
	
	boolean isUnique();
	
	/**
	 * Method that saves in a temporary list a new custom piece that can be used during the game.
	 * 
	 * @param tempList: the temporary list in which will be save the new custom piece, it can be empty if the user has not add any custom piece.
	 */
	void saveTempPiece(Optional<List<Block>> tempList);
	
	/**
	 * Method that saves permanently in the logged user's JSON file a new custom piece that can be used during the game.
	 * 
	 * @param player: the current logged user in which will be added a new custom piece in his custom piece list.
	 */
	void savePlayerPiece(Player player);
	
	/**
	 * @return a String that show the current parameters of the custom piece that has been drawn by the user.
	 */
	String toString();
	
//	/**
//	 * @return an object of Block class that has the characteristics of the current Custom Piece class parameters.
//	 */
//	Block getBlockCostumPiece();

}
