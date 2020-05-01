package GameLogic;

public class ScoreImpl implements Score {
	
	private int score = 0;
	private final static int levelUp = 100;

	@Override
	public void addPoints(int combo) {
		int points = 0;
		for (int i = 0; i < combo; i++) {
			points += (combo - i) * 10;
		}
		this.score = this.score + points;
	}

	@Override
	public int getLevelIncrement() {
		return this.score / levelUp;
	}

	@Override
	public int getScore() {
		return this.score;
	}

}
