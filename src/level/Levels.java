package level;

/**
 * This class models the levels of the play.
 * Their parameter represents the SPEED (there's a different speed for all the levels)
 * @author Elisa Albertini
 *
 */
public enum Levels {

	LEVEL_1(1000), LEVEL_2(950), LEVEL_3(900), LEVEL_4(850), LEVEL_5(800), LEVEL_6(750), LEVEL_7(700), LEVEL_8(650),
	LEVEL_9(600), LEVEL_10(550);

	private final int speed;

	private Levels(int speed) {
		this.speed = speed;
	}

	/**
	 * this methods
	 * @return the speed associated to the level
	 */
	public int getSpeed() {
		return this.speed;
	}

	/**
	 * this methods
	 * @return the next level
	 */
	public Levels getNextLevel() {
		final Levels newLevel;
		switch (this) {
		case LEVEL_1:
			newLevel = Levels.LEVEL_2;
			break;
		case LEVEL_2:
			newLevel = Levels.LEVEL_3;
			break;
		case LEVEL_3:
			newLevel = Levels.LEVEL_4;
			break;
		case LEVEL_4:
			newLevel = Levels.LEVEL_5;
			break;
		case LEVEL_5:
			newLevel = Levels.LEVEL_6;
			break;
		case LEVEL_6:
			newLevel = Levels.LEVEL_7;
			break;
		case LEVEL_7:
			newLevel = Levels.LEVEL_8;
			break;
		case LEVEL_8:
			newLevel = Levels.LEVEL_9;
			break;
		case LEVEL_9:
			newLevel = Levels.LEVEL_10;
			break;
		default:
			newLevel = Levels.LEVEL_10;
			break;
		}
		return newLevel;
	}

}
