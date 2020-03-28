package thread;

import GameLogic.*;
import movements.*;
import speed.Speed;
import thread.MyThread;

/**
 * this class implements threadGestion
 * 
 * @author Elisa Albertini
 *
 */
public class ThreadGestionImpl implements threadGestion {

	private final Speed speed;
	private final Game game;
	private Thread thread;
	private Movements movement;

	// TODO//la speed va sicuro da un'altra parte

	public ThreadGestionImpl(Speed speed, Game game) {

		this.speed = speed;
		this.game = game;
		this.movement = new MovementsImpl(this.game.getCurrent(), this.game);
	}

	/**
	 * this method creates a thread of type MyThread and runs it. It wait for its
	 * dies and after that the create a new object Movement with the new current
	 * piece.
	 */
	private void threadRunAndDeath() {

		this.thread = new Thread(new MyThread(this.speed, this.movement));
		this.thread.run();
		try {
			this.thread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		this.movement = new MovementsImpl(this.game.getCurrent(), this.game);
		// todo//anything needs to be done after the death of the threads
	}

	/**
	 * this methods loop the threads until the end of the play (game over)
	 */
	@Override
	public void startPlay() {
		// TODO//controllo sul gameover
		while (this.game.gameOver())
			this.threadRunAndDeath();
	}

}
