package timer;

import java.awt.event.*;
import javax.swing.*;
import GameLogic.*;
import controls.TetrisKeyListener;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import speed.*;

/**
 * this class implements the interface MyTimerBuilder and return the
 * implementation of MyTimer
 * 
 * @author Elisa Albertini
 *
 */
public class MyTimerBuilderImpl implements MyTimerBuilder {

	private Speed speed;
	private Movements movements;
	private Game game;
	private ViewGame view;
	private Holdbox holdbox;
	private boolean isSpeed = false;
	private boolean isMovements = false;
	private boolean isGame = false;
	private boolean isView = false;
	private boolean isHoldbox = false;
	private boolean isBuilt = false;
	private TetrisKeyListener controls;
	private boolean isControls;

	private static void check(boolean bool) {
		if (!bool)
			throw new IllegalStateException();
	}

	@Override
	public MyTimerBuilder setSpeed(Speed speed) {
		check(!this.isBuilt);
		this.speed = speed;
		this.isSpeed = true;
		return this;
	}

	@Override
	public MyTimerBuilder setMoviments(Movements movements) {
		check(!this.isBuilt);
		this.movements = movements;
		this.isMovements = true;
		return this;
	}

	@Override
	public MyTimerBuilder setGame(Game game) {
		check(!this.isBuilt);
		this.game = game;
		this.isGame = true;
		return this;
	}

	@Override
	public MyTimerBuilder setView(ViewGame view) {
		check(!this.isBuilt);
		this.view = view;
		this.isView = true;
		return this;
	}

	@Override
	public MyTimerBuilder setHoldbox(Holdbox holdbox) {
		check(!this.isBuilt);
		this.holdbox = holdbox;
		this.isHoldbox = true;
		return this;
	}

	@Override
	public MyTimerBuilder setControls(TetrisKeyListener controls) {
		check(!this.isBuilt);
		this.controls = controls;
		this.isControls = true;
		return this;
	}

	@Override
	public MyTimer build() {
		check(this.isSpeed);
		check(this.isMovements);
		check(this.isGame);
		check(this.isView);
		check(this.isHoldbox);
		check(this.isControls);
		check(!this.isBuilt);
		this.isBuilt = true;

		return new MyTimer() {

			private Timer timer;
			private ActionListener taskPerformer;
			private boolean isDead;
			//i use this bool to check the stop and the restart from the playController
			private boolean isStopped = false;
			//TODO
			//int n = 0;

			@Override
			public void start() {
				this.initActionListener();
				this.timer = new Timer(speed.getPause(), taskPerformer);
				this.timer.start();
			}
			
			@Override
			public void stop() {
				if(!this.isStopped) {
					this.timer.stop();
					this.isStopped = true;
				}
			}
			
			@Override
			public void restart() {
				if(this.isStopped) {
				this.timer.restart();
				this.isStopped = false;
				}
			}
			
			@Override
			public void initPlayGroundAndPlay() {
				holdbox.activateAccess();// this is for holdbox gestion
				MovementsBuilder movementsToBuild = new MovementsBuilderImpl();
				movements = movementsToBuild.setPiece(game.getCurrent()).setGame(game).build();
				controls.setMovements(movements);// I set the new object movement to the controls
				view.drawBoard(game.getBoard());// redraw the board
				view.drawPreview(game.getNext().getCoordinates(), game.getNext().getColor());// redraw the
																								// preview
			}

			private void timerDeathAndCreation(int stop) {
				this.isDead = false;
				switch (stop) {
				case 1:// instantPositioning//accelerated speed//level up
					this.timer.stop();
					break;
				case 2:// normal death
					//System.out.println("place");
					speed.initPause(); // the piece must have the "normal" speed when it starts running//TODO non credo serva
					game.placePiece();// notify the death of the piece to the game
					this.timer.stop();
					this.isDead = true;
					break;
				case 3:// hold death
					//System.out.println("morto");
					speed.initPause();//TODO non credo serva
					game.hold();// notify the piece is hold
					this.timer.stop();
					this.isDead = true;
					break;
				}
				if (!game.isOver()) {
					if (this.isDead)
						this.initPlayGroundAndPlay();
					this.timer.setInitialDelay(speed.getPause());
						this.timer.restart();
				}else {
					System.out.println("exit");
					//System.exit(0);//TODO//senza questo sbrocca!!!
					//TODO questo non serve dato che non ne faccio mai il restart
					//=>//this.timer.stop();
				}
			}

			private void initActionListener() {
				this.taskPerformer = new ActionListener() {
					public void actionPerformed(ActionEvent evt) {
						action();
					}
				};
			}
			
			private void action() {
				//n++;
				//System.out.println("vado " + n);
				if (!movements.dropDown()) 
					timerDeathAndCreation(2);
				//TODO this versio has the meccanic implementation of instantPositioning
				if (/*speed.getPause() != timer.getDelay() && speed.getPause() == speed.getIstantPositioning()||*/
						 speed.getPause() != timer.getDelay() &&speed.getPause() == speed.getAcceleratedSpeed()
						|| speed.getPause() != timer.getDelay() &&speed.getPause() == speed.getAbsolutePause()) {//TODO//levelUp case would be covered by the last case
					timerDeathAndCreation(1);
					}
				SwingUtilities.invokeLater(
						() -> view.drawPiece(game.getCurrent().getPiece(), game.getCurrent().getColor()));
				if (holdbox.isActivated()) {
					System.out.println("hold");
					holdbox.deactivate();
					timerDeathAndCreation(3);
				}
			}
		};
	}
}
