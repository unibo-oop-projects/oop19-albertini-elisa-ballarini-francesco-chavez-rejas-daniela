package timer;

import java.awt.event.*;
import java.util.concurrent.atomic.AtomicBoolean;

import javax.swing.*;
import movements.*;
import playController.PlayController;

/**
 * this class implements the interface MyTimerBuilder and return the
 * implementation of MyTimer
 * 
 * @author Elisa Albertini
 *
 */
public final class MyTimerBuilderImpl implements MyTimerBuilder {

	private PlayController playController;
	private boolean isController;
	private boolean isBuilt = false;

	private static void check(boolean bool) {
		if (!bool)
			throw new IllegalStateException();
	}

	@Override
	public MyTimerBuilder setController(PlayController playController) {
		check(!this.isController);
		this.playController = playController;
		this.isController = true;
		return this;
	}

	@Override
	public MyTimer build() {
		check(this.isController);
		check(!this.isBuilt);
		this.isBuilt = true;

		return new MyTimer() {

			private final ActionListener taskPerformer = this.initActionListener();
			private final Timer timer = new Timer(playController.getSpeed().getPause(), taskPerformer);
			//TODO// non è final porca zozza
			private final MovementsBuilder movementsToBuild = new MovementsBuilderImpl();
			private final Movements movements = movementsToBuild.setPiece(playController.getGame().getCurrent())
					.setGame(playController.getGame()).build();
			// i use this bool to check the stop and the restart from the playController

			@Override
			public void start() {
				this.timer.start();
			}

			@Override
			public void stop() {
				this.timer.stop();
			}

			@Override
			public void restart() {
				this.timer.restart();
			}

			@Override
			public void initPlayGroundAndPlay() {
				playController.getHoldBox().activateAccess();// this is for holdbox gestion
				/*MovementsBuilder movementsToBuild = new MovementsBuilderImpl();
				movements = movementsToBuild.setPiece(playController.getGame().getCurrent())
						.setGame(playController.getGame()).build();*/
				this.movements.setPiece(playController.getGame().getCurrent());
				playController.getControls().setMovements(movements);// I set the new object movement to the controls
				playController.getView().drawBoard(playController.getGame().getBoard());// redraw the board
				playController.getView().drawPreview(playController.getGame().getNext().getCoordinates(),
						playController.getGame().getNext().getColor());// redraw the
				// preview
			}

			private void timerDeathAndCreation(int stop) {
				AtomicBoolean isDead = new AtomicBoolean();
				isDead.set(false);
				switch (stop) {
				case 1:// instantPositioning//accelerated speed//level up
					this.timer.stop();
					break;
				case 2:// normal death
						// System.out.println("place");
					playController.getSpeed().initPause(); // the piece must have the "normal" speed when it starts
															// running//TODO non credo serva
					playController.getGame().placePiece();// notify the death of the piece to the game
					this.timer.stop();
					isDead.set(true);
					break;
				case 3:// hold death
						// System.out.println("morto");
						// speed.initPause();//TODO non credo serva
					playController.getGame().hold();// notify the piece is hold
					this.timer.stop();
					isDead.set(true);
					break;
				}
				if (!playController.getGame().isOver()) {
					if (isDead.get())
						this.initPlayGroundAndPlay();
					this.timer.setInitialDelay(playController.getSpeed().getPause());
					this.timer.restart();
				} else {
					System.out.println("exit");
					// TODO
				}
			}

			private ActionListener initActionListener() {
				return new ActionListener() {
					public void actionPerformed(ActionEvent evt) {
						action();
					}
				};
			}

			private void action() {
				if (!movements.dropDown())
					timerDeathAndCreation(2);
				// TODO this versio has the meccanic implementation of instantPositioning
				if (/*
					 * speed.getPause() != timer.getDelay() && speed.getPause() ==
					 * speed.getIstantPositioning()||
					 */
				playController.getSpeed().getPause() != timer.getDelay()
						&& playController.getSpeed().getPause() == playController.getSpeed().getAcceleratedSpeed()
						|| playController.getSpeed().getPause() != timer.getDelay() && playController.getSpeed()
								.getPause() == playController.getSpeed().getAbsolutePause()) {// TODO//levelUp case
																								// would be covered by
																								// the last case
					timerDeathAndCreation(1);
				}
				// TODO//non penso che qua serva invoke later!!
				SwingUtilities.invokeLater(
						() -> playController.getView().drawPiece(playController.getGame().getCurrent().getPiece(),
								playController.getGame().getCurrent().getColor()));
				if (playController.getHoldBox().isActivated()) {
					System.out.println("hold");
					playController.getHoldBox().deactivate();
					timerDeathAndCreation(3);
				}
			}
		};
	}
}
