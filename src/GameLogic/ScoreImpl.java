package GameLogic;
import level.Levels;
import sound.Sound;

public class ScoreImpl implements Score {
	
	private int score = 0;
	private int pointsToNextLevel;
	private final static int levelUp = 150;
	private Levels level;
	private Sound sound;
	
	public ScoreImpl(Levels level, Sound sound) {
		this.level = level;
		this.pointsToNextLevel = levelUp;
		this.sound = sound;
	}

	@Override
	public void addPoints(int combo) {
		int points = 0;
		for (int i = 0; i < combo; i++) {
			points += (combo - i) * 10;
		}
		this.score = this.score + points;
		this.pointsToNextLevel = this.pointsToNextLevel - points;
		if (this.pointsToNextLevel < 0) {
			if (!this.level.getNextLevel().equals(this.level)) {
				this.level = this.level.getNextLevel();
				this.sound.play("level_up_sound.wav");
			}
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
