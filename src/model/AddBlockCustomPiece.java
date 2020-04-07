package model;

import java.util.List;

import GameLogic.Block;

public interface AddBlockCustomPiece {
	
	List<Block> getList();
	
	void addPiece(Block newPiece);

}
