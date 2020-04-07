package thread;

import java.awt.event.*;
import javax.swing.*;
import GameLogic.*;
import controls.TetrisKeyListener;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import speed.*;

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
			@Override
			public void start() {
				this.initActionListener();
				System.out.println("sto pre creare il timer "+ speed.getPause());
				this.timer = new Timer(speed.getPause(),taskPerformer);
				this.timer.start();
			}
			private void timerDeathAndCreation(int stop) {
				
				switch(stop) {
					case 1://instantPositioning
						this.timer.stop();
						break;
					case 2://acceleratedSpeed
						this.timer.stop();
						break;
					case 3://normal death
						speed.initPause(); // the piece must have the "normal" speed when it starts running
						game.placePiece();// notify the death of the piece to the game
						this.timer.stop();
						break;
					case 4://hold death
						game.hold();// notify the piece is hold
						this.timer.stop();
						break;
					}
				if(!game.isOver()) {
					holdbox.activateAccess();//this is for holdbox gestion
					//TODO//non serve in tutti i casi rifare il movimento
					MovementsBuilder movementsToBuild = new MovementsBuilderImpl();
					movements = movementsToBuild.setPiece(game.getCurrent()).setGame(game).build();
					controls.setMovements(movements);//I set the new object movement to the controls
					MyTimerBuilder timer = new MyTimerBuilderImpl();
					MyTimer tim = timer.setGame(game).setHoldbox(holdbox).setMoviments(movements).setSpeed(speed).setView(view).setControls(controls).build();
					tim.start();
					view.drawBoard(game.getBoard());// redraw the board
					view.drawPreview(game.getNext().getCoordinates(), game.getNext().getColor());// redraw the preview
				}
			}
			
			private void initActionListener() {
				this.taskPerformer = new ActionListener() {
		            public void actionPerformed(ActionEvent evt) {
		            	if(speed.getPause()!=timer.getDelay() && speed.getPause()== speed.getIstantPositioning()) 
		            		timerDeathAndCreation(1);
		            	else if(speed.getPause()!=timer.getDelay() && speed.getPause()== speed.getAcceleratedSpeed()) 
		            		timerDeathAndCreation(2);
		            		
		            	
		            	SwingUtilities.invokeLater(() ->view.drawPiece(game.getCurrent().getPiece(), game.getCurrent().getColor()));
												
						if (holdbox.isActivated()) {
							//System.out.println(" ==> holdbox attivata");
							holdbox.deactivate();
							timerDeathAndCreation(4);
						}
						if(!movements.dropDown()) {
							timerDeathAndCreation(3);
						}
		            }
		        };
			}
			
		};
	}
}
