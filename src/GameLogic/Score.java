package GameLogic;

import level.Levels;

public interface Score {
	
	void addPoints();
	
	Levels getLevel();
	
	int getScore();
	
}
