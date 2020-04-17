package login;

import java.util.List;
import GameLogic.Block;

public interface Player {

	static Player of(String name) {
		return new PlayerImpl(name);
	}
	
	void addCustomPiece(Block customPiece);
	
	List<Block> getCustomPiece();

	Integer getBestScore();

	void setBestScore(Integer bestScore);

	String getName();
	
	void setName(String name);
	
	String getCountry();
	
	void setCountry(String country);

}
