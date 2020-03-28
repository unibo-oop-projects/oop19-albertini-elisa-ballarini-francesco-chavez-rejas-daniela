package thread;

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
	private boolean isTerminated;

	public MyThread(Speed speed, Movements movements) {

		this.speed = speed;
		this.movements = movements;
		this.isTerminated = false;
	}

	/**
	 * this method defines the body of the specific thread. The current piece stays
	 * in a position for a number of milliseconds (sleeps) and after that it goes
	 * down (and in that moment the piece is redrawn). When it can't go down the thread dies.
	 */
	public void run() {

		while (this.isTerminated) {
			try {
				Thread.sleep(this.speed.getPause());
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			this.isTerminated = this.movements.dropDown();
			// TODO//function to draw the new position of the piece;
		}
	}

}
