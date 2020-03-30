package controller;

import java.awt.Color;

import pair.Pair;

public interface ControllerCustomPiece extends Controller {

	/**
	 * Method that change the color of the pieces if the newColor is different from the old one.
	 * 
	 * @param newColor : color with which replace the old one.
	 */
	void setCurrentColor (Color newColor);
	
	/**
	 * Method that update the set of hit squares.
	 * If the parameter is in the set it is removed, on the other hand it is added to it.
	 * 
	 * @param hitSquare: the pair that has been hit by the user.
	 */
	void hit(Pair<Integer,Integer> hitSquare);
	
}
