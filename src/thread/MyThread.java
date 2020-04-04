package thread;

import GameLogic.*;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import speed.*;

/**
 * this class is supposed to manage the thread of the current piece on the
 * playground
 * 
 * @author Elisa Albertini
 */
public class MyThread implements Runnable {

	private final Speed speed;
	private final Movements movements;
	private final Game game;
	private final ViewGame view;
	private final Holdbox holdbox;
	private boolean isRunning = false;
	private boolean isDroppedDown = false;

	public MyThread(Speed speed, Movements movements, Game game, ViewGame view, Holdbox holdbox) {

		this.speed = speed;
		this.movements = movements;
		this.game = game;
		this.view = view;
		this.holdbox = holdbox;
	}

	/**
	 * this method defines the body of the specific thread. The current piece stays
	 * in a position for a number of milliseconds (sleeps) and after that it goes
	 * down (and in that moment the piece is redrawn). When it can't go down the
	 * thread dies.
	 */
	public void run() {

		while (this.isRunning && this.isDroppedDown) {
			try {
				Thread.sleep(this.speed.getPause());
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			// TODO //call the function to controll the hold case
			if (this.holdbox.isActivated()) {
				this.holdbox.deactivate();
				this.isRunning = false;
			}

			this.isDroppedDown = this.movements.dropDown();
			this.view.drawPiece(this.game.getCurrent().getCoordinates(), this.game.getCurrent().getColor());
		}
		if (this.isRunning)
			this.game.placePiece();// notify the death of the piece to the game
		else
			this.game.hold();// notify the piece is hold

	}

}
