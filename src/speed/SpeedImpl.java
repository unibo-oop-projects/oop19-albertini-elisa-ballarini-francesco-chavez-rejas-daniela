package speed;

import movements.*;
import playController.*;

/**
 * This class implements the interface Speed.
 */
public final class SpeedImpl implements Speed {
	private final PlayController playController;
	private int currentPause;
	//private Levels level = Levels.LEVEL_1;//VA SOSTITUITO//TODO

	// bisogna fare un campo in game. tutte e volte che si aggiunge un punto si
	// controlla se va saltato un livello. in caso positivo si cambia
	// la funzione per tale controllo è in levelModel

	public SpeedImpl(final PlayController playController) {
		this.playController = playController;
		this.currentPause = this.playController.getGame().getScore().getLevel().getSpeed();
		System.out.println(this.currentPause);
	}

	@Override
	public void initPause() {
		this.currentPause = this.playController.getGame().getScore().getLevel().getSpeed();
	}

	@Override
	public int getPause() {
		return this.currentPause;
	}

	@Override
	public void acceleratedSpeed() {
		this.currentPause = ACCELERATED_SPEED;
	}

	/**
	 * this method
	 * 
	 * @return if it's possible to lower the quantity of milliseconds (pause cannot
	 *         fall below 100 ms)
	 */
	/*
	 * private boolean canLowerSpeed() { if (this.pause <= LOWER_BOUND) return
	 * false; return true;
	 * 
	 * }
	 */

	// TODO//choose witch one you want to use
	/*
	 * public void istantPositioning() { currentPause = ISTANT_POSITIONING; }
	 */

	@Override
	public void istantPositioning(final Movements movement) {
		while (movement.dropDown())
			;
	}

	// sarebbe da levale
	/*
	 * public void levelUp() { if (this.canLowerSpeed()) { this.pause = this.pause -
	 * DECREASE; } }
	 */

	// mai servito
	/*
	 * @Override public int getIstantPositioning() { return ISTANT_POSITIONING; }
	 */

	// questo c'è in level
	/*
	 * @Override public int getAcceleratedSpeed() { return ACCELERATED_PAUSE; }
	 */

	/*@Override//TODO leva quando avreai accesso a level da game
	public int getAbsolutePause() {
		return level.getSpeed();
	}*/
}
