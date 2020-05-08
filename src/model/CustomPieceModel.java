package model;

import java.awt.Color;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import GameLogic.Block;
import login.Player;
import pair.Pair;

/**
 * Interface for the model part of the creation of a custom piece in the
 * application.
 */
public interface CustomPieceModel {

    /**
     * @param hit : the coordinates, as a Pair, to add at the list of the squares
     *            hit by the user.
     */
    void add(Pair<Integer, Integer> hit);

    /**
     * Method that deletes the square passed as parameter from the grid.
     * 
     * @param deleteSquare : the coordinates, as a Pair, to remove by the list of
     *                     squares hit by the user.
     */
    void delete(Pair<Integer, Integer> deleteSquare);

    /**
     * Method that sets the new color of the squares based on the parameter,
     * replacing the old one.
     * 
     * @param newColor : the new color of the squares.
     */
    void setColor(Color newColor);

    /**
     * @return the current color of the squares.
     */
    Color getCurrentColor();

    /**
     * Method that return the squares hit at the moment.
     * 
     * @return the set of coordinates of the squares hit by the user.
     */
    Set<Pair<Integer, Integer>> getHitSquares();

//    void setHitSquares(Set<Pair<Integer, Integer>> hitSquares);

    /**
     * Method that sets to the default value all the parameters.
     */
    void refresh();

    /**
     * Method that create a Block object {@inheritDoc} //TODO put the Block JavaDoc
     * to explain it better from current parameters of the class and saves it in a
     * file.
     */
    void savePiece();

    boolean isUnique();

    /**
     * Method that saves in a temporary list a new custom piece that can be used
     * during the game.
     * 
     * @param rtList: the temporary list in which will be save the new custom piece,
     *                it can be empty if the user has not add any custom piece.
     */
    void saveRtPiece(Optional<List<Block>> rtList);

    /**
     * Method that saves permanently in the logged user's JSON file a new custom
     * piece that can be used during the game.
     * 
     * @param player: the current logged user in which will be added a new custom
     *                piece in his custom piece list.
     */
    void savePlayerPiece(Player player);

    /**
     * @return a String that show the current parameters of the custom piece that
     *         has been drawn by the user.
     */
    String toString();

//	/**
//	 * @return an object of Block class that has the characteristics of the current Custom Piece class parameters.
//	 */
//	Block getBlockCostumPiece();

}
