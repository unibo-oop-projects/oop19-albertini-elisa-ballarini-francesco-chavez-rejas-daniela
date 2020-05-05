package level;

/**
 * This class models the levels of the play. Their parameter represents the
 * SPEED (there's a different speed for all the levels)
 */
public enum Levels {

	LEVEL_1(1000), LEVEL_2(900), LEVEL_3(800), LEVEL_4(700), LEVEL_5(600), LEVEL_6(550), LEVEL_7(500), LEVEL_8(450),
	LEVEL_9(400), LEVEL_10(350);

	private final int speed;
	private static Levels[] vals = values();

	private Levels(int speed) {
		this.speed = speed;
	}

	/**
	 * This methods
	 * 
	 * @return the speed associated to the level
	 */
	public int getSpeed() {
		return this.speed;
	}

	/**
	 * this methods
	 * 
	 * @return the next level
	 */
	public Levels getNextLevel() {
		final int next = this.ordinal() + 1;//the index of the next level
		if (next < vals.length)//if it is minus then the numbers of level
			return vals[(this.ordinal() + 1)];//return that level
		else
			return LEVEL_10;//otherwisw return level 10
	}

}
