package GameLogic;

import level.Levels;

public class ScoreImpl implements Score {
	
	private int score = 0;
	private int pointsToNextLevel;
	private final static int levelUp = 100;
	private Game game;
	private Levels level;
	
	public ScoreImpl(Game game, Levels level) {
		this.game = game;
		this.level = level;
		this.pointsToNextLevel = levelUp;
	}

	@Override
	public void addPoints() {
		int points = 0;
		for (int i = 0; i < this.game.getBoard().countEliminatedRows(); i++) {
			points += (this.game.getBoard().countEliminatedRows() - i) * 10;
		}
		this.score = this.score + points;
		this.pointsToNextLevel = this.pointsToNextLevel - points;
		if (this.pointsToNextLevel < 0) {
			this.level = this.level.getNextLevel();
			this.pointsToNextLevel = this.pointsToNextLevel + levelUp;
		}
	}
	
	@Override
	public int getScore() {
		return this.score;
	}

	@Override
	public Levels getLevel() {
		return this.level;
	}

}
