package thread;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingUtilities;
import javax.swing.Timer;

import GameLogic.*;
import controls.*;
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

	//TODO //private final MovementsBuilder movementsToBuild = new MovementsBuilderImpl();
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
			private volatile boolean isGameOver = false;
			Thread thread;

			/**
			 * this method creates a thread of type MyThread and runs it. It wait for its
			 * dies and after that the create a new object Movement with the new current
			 * piece.
			 */
			private void threadRunAndDeath() {
				System.out.println("==> threadManager");
				holdbox.activateAccess();//this is for holdbox gestion
				System.out.println("================================> bool holdbox =>" + holdbox.isActivated());
				speed.initPause(); // the piece must have the "normal" speed when it starts running
				//TODO//prova
				MovementsBuilder movementsToBuild = new MovementsBuilderImpl();
				movements = movementsToBuild.setPiece(game.getCurrent()).setGame(game).build();
				controls.setMovements(movements);//I set the new object movement to the controls
				//TODO this two calls are not permanently here, just if it's right
				view.drawPreview(game.getNext().getCoordinates(), game.getNext().getColor());// redraw the preview
				view.drawBoard(game.getBoard());// redraw the board
				MyTimerBuilder timer = new MyTimerBuilderImpl();
				MyTimer tim = timer.setGame(game).setHoldbox(holdbox).setMoviments(movements).setSpeed(speed).setView(view).setControls(controls).build();
				tim.start();
			}
			

			/**
			 * this methods loop the threads until the end of the play (game over)
			 */
			@Override
			public void startPlay() {  
				this.threadRunAndDeath();
							
			}
		};
	}
}
