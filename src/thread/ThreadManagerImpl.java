package thread;


import GameLogic.*;
import movements.*;
import speed.*;


/**
 * this class implements the interface ThreadManagerBuilder and return the
 * implementation of ThreadManager
 * 
 * @author Elisa Albertini
 *
 */
public class ThreadManagerImpl implements ThreadManagerBuilder {

	private final MovementsBuilder movementsToBuild = new MovementsBuilderImpl(); 
	private Speed speed;
	private Game game;
	private Thread thread;
	private Movements movement;
	private boolean isSpeed = false;
	private boolean isGame = false;
	private boolean isBuilt = false;

	private static void check(boolean bool) {

		if (!bool)
			throw new IllegalStateException();
	}

	@Override
	public ThreadManagerBuilder setSpeed(Speed speed) {

		check(!this.isBuilt);
		this.speed = speed;
		this.isSpeed = true;
		return this;
	}

	@Override
	public ThreadManagerBuilder setGame(Game game) {

		check(!this.isBuilt);
		this.game = game;
		this.isGame = true;
		return this;

	}

	@Override
	public ThreadManager build() {

		check(this.isSpeed);
		check(this.isGame);
		check(!this.isBuilt);
		this.isBuilt = true;

		return new ThreadManager() {

			/**
			 * this method creates a thread of type MyThread and runs it. It wait for its
			 * dies and after that the create a new object Movement with the new current
			 * piece.
			 */
			private void threadRunAndDeath() {

				thread = new Thread(new MyThread(speed, movement));
				thread.run();
				try {
					thread.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				speed.initPause(); //the piece must have the "normal" speed when it starts running
				movement = movementsToBuild.setPiece(game.getCurrent()).setGame(game).build();
				// TODO//anything needs to be done after the death of the threads
				// dovrò passare a frank il nuovo oggetto movimento ogni volta che ne faccio
				// uno!
			}

			/**
			 * this methods loop the threads until the end of the play (game over)
			 */
			@Override
			public void startPlay() {

				while (game.isOver())
					this.threadRunAndDeath();
			}
		};
	}

}
