package speed;

import movements.*;

/**
 * this class implements the interface SpeedBuilder and return the
 * implementation of Speed
 * 
 * @author Elisa Albertini
 *
 */
public final class SpeedImpl implements Speed {
	//private final static int ISTANT_POSITIONING = 0;
	private int pause;//potrei farlo final e metterlo sempre uguale alla velocità corrispondente al livello
	//così non serve più level up pechè cambia automaticamente
	private int currentPause;//in tal caso questo non servirebbe più
	
	//bisogna fare un campo in game. tutte e volte che si aggiunge un punto si controlla se va saltato un livello. in caso positivo si cambia
	//la funzione per tale controllo è in levelModel
	
	public SpeedImpl(final int pause){
		this.pause = pause;
		this.currentPause = this.pause;
	}

	@Override
	public void initPause() {
		this.currentPause = this.pause;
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
	/*private boolean canLowerSpeed() {
		if (this.pause <= LOWER_BOUND)
			return false;
		return true;

	}*/

	// TODO//choose witch one you want to use
	/*
	 * public void istantPositioning() { currentPause = ISTANT_POSITIONING; }
	 */

	@Override
	public void istantPositioning(final Movements movement) {
		while (movement.dropDown());
	}

	//sarebbe da levale
	/*public void levelUp() {
		if (this.canLowerSpeed()) {
			this.pause = this.pause - DECREASE;
		}
	}*/

	//mai servito
/*	@Override
	public int getIstantPositioning() {
		return ISTANT_POSITIONING;
	}*/

	//questo c'è in level
/*	@Override
	public int getAcceleratedSpeed() {
		return ACCELERATED_PAUSE;
	}*/

	@Override
	public int getAbsolutePause() {
		return this.pause;
	}
}
