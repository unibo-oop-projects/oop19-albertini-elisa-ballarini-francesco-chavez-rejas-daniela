package thread;

import GameLogic.*;
import controls.TetrisKeyListener;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import speed.*;

/**
 * this class implements the interface ThreadManagerBuilder and return the
 * implementation of ThreadManager
 * 
 * @author Elisa Albertini
 *
 */
public class ThreadManagerBuilderImpl implements ThreadManagerBuilder {

	private final MovementsBuilder movementsToBuild = new MovementsBuilderImpl();
	private Speed speed;
	private Game game;
	private ViewGame view;
	private Thread thread;
	private Movements movements;
	private Holdbox holdbox;
	private TetrisKeyListener controls;
	private boolean isSpeed = false;
	private boolean isGame = false;
	private boolean isView = false;
	private boolean isHoldbox = false;
	private boolean isBuilt = false;
	private boolean isControls = false;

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
	public ThreadManagerBuilder setView(ViewGame view) {
		check(!this.isBuilt);
		this.view = view;
		this.isView = true;
		return this;
	}

	@Override
	public ThreadManagerBuilder setHoldbox(Holdbox holdbox) {
		check(!this.isBuilt);
		this.holdbox = holdbox;
		this.isHoldbox = true;
		return this;
	}
	
	@Override
	public ThreadManagerBuilder setControls(TetrisKeyListener controls) {
		check(!this.isBuilt);
		this.controls = controls;
		this.isControls = true;
		return this;
	}

	@Override
	public ThreadManager build() {

		check(this.isSpeed);
		check(this.isGame);
		check(this.isView);
		check(this.isHoldbox);
		check(this.isControls);
		check(!this.isBuilt);
		this.isBuilt = true;

		return new ThreadManager() {
			private boolean needToChange = false;
			private boolean isGameOver = false;
			//TODO leva//private MyThreadBuilder myThread = new MyThreadBuilderImpl();

			/**
			 * this method creates a thread of type MyThread and runs it. It wait for its
			 * dies and after that the create a new object Movement with the new current
			 * piece.
			 */
			private void threadRunAndDeath() {
				System.out.println("==> threadManager");
				speed.initPause(); // the piece must have the "normal" speed when it starts running
				movements = movementsToBuild.setPiece(game.getCurrent()).setGame(game).build();
				controls.setMovements(movements);//I set the new object movement to the controls
				//TODO this two calls are not permanently here, just if it's right
				view.drawPreview(game.getNext().getPiece(), game.getCurrent().getColor());// redraw the preview
				view.drawBoard(game.getBoard());// redraw the board
				
				MyThreadBuilder myThread = new MyThreadBuilderImpl();
				thread = new Thread(myThread.setSpeed(speed).setMoviments(movements).setGame(game).setView(view)
						.setHoldbox(holdbox).build()); 
				thread.run();
				try {
					thread.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				// this controls if the piece can be hold or not
				if (!holdbox.isActivated()) {
					if (this.needToChange) {
						holdbox.activate();
					} else
						this.needToChange = !this.needToChange;
				}
				System.out.println("================================> bool holdbox" + holdbox.isActivated());
				//TODO// i tried to put this two calls at the beginning of the function, if they work well delete this
				//view.drawPreview(game.getNext().getPiece(), game.getCurrent().getColor());// redraw the preview
				//view.drawBoard(game.getBoard());// redraw the board
			}

			/**
			 * this methods loop the threads until the end of the play (game over)
			 */
			@Override
			public void startPlay() {
				while (!this.isGameOver) {
					this.threadRunAndDeath();
					this.isGameOver = game.isOver();
					System.out.println("isGameOver=>" + this.isGameOver);
				}
				System.out.println("========> GAME OVER");
			}
		};
	}
}
