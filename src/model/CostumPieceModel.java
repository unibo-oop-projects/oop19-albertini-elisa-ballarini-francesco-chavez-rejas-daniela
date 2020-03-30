package model;

import java.awt.Color;
import java.util.Set;

import pair.Pair;

public interface CostumPieceModel {

void add(Pair<Integer,Integer> hit);
	
	void delete(Pair<Integer,Integer> deleteSquare);
	
	void setColor(Color newColor);
	
	Color getCurrentColor();
	
	Set<Pair<Integer,Integer>> getSquares();
	
	void refresh();
	
}
