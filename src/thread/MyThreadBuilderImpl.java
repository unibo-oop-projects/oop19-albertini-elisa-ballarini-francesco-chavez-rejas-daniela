package thread;

import javax.swing.SwingUtilities;

import GameLogic.*;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import speed.*;

public class MyThreadBuilderImpl implements MyThreadBuilder {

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

	private static void check(boolean bool) {
		if (!bool)
			throw new IllegalStateException();
	}

	@Override
	public MyThreadBuilder setSpeed(Speed speed) {
		check(!this.isBuilt);
		this.speed = speed;
		this.isSpeed = true;
		return this;
	}

	@Override
	public MyThreadBuilder setMoviments(Movements movements) {
		check(!this.isBuilt);
		this.movements = movements;
		this.isMovements = true;
		return this;
	}

	@Override
	public MyThreadBuilder setGame(Game game) {
		check(!this.isBuilt);
		this.game = game;
		this.isGame = true;
		return this;
	}

	@Override
	public MyThreadBuilder setView(ViewGame view) {
		check(!this.isBuilt);
		this.view = view;
		this.isView = true;
		return this;
	}

	@Override
	public MyThreadBuilder setHoldbox(Holdbox holdbox) {
		check(!this.isBuilt);
		this.holdbox = holdbox;
		this.isHoldbox = true;
		return this;
	}

	@Override
	public Runnable build() {
		check(this.isSpeed);
		check(this.isMovements);
		check(this.isGame);
		check(this.isView);
		check(this.isHoldbox);
		check(!this.isBuilt);
		this.isBuilt = true;

		return new Runnable() {

			private boolean isRunning = true;
			private boolean isDroppedDown = true;

			@Override
			public void run() {
				System.out.println("=> NUOVO PEZZO");
				while (this.isRunning && this.isDroppedDown) {
					//TODO//the view must operate in this way with thead. Will it work?
					System.out.println("disegno il pezzo");
					SwingUtilities.invokeLater(() ->view.drawPiece(game.getCurrent().getPiece(), game.getCurrent().getColor()));//TODO
					System.out.println("sleep =>"+ speed.getPause());
					try {
						Thread.sleep(speed.getPause());
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					System.out.println("==> fuori dalla sleep");
					
					if (holdbox.isActivated()) {
						System.out.println(" ==> holdbox attivata");
						holdbox.deactivate();
						this.isRunning = false;
					}

					System.out.println("caduto =>" + game.getCurrent().getTop());
					System.out.println("=> " + game.getCurrent().getTop());
					System.out.println("=> " + game.getCurrent().getCoordinates());
					this.isDroppedDown = movements.dropDown();
					
					//TODO// i tried to put this two calls at the beginning of the function, if they work well delete this
					//SwingUtilities.invokeLater(() ->view.drawPiece(game.getCurrent().getPiece(), game.getCurrent().getColor()));
					//view.drawPiece(game.getCurrent().getCoordinates(), game.getCurrent().getColor());
				}
				System.out.println("===> PEZZO MORTO");
				
				if (this.isRunning) {
					game.placePiece();// notify the death of the piece to the game
					System.out.println("========> placePiece");
					System.out.println("cimitero =>" + game.getBoard().isEmpty());
				}else
					game.hold();// notify the piece is hold
			}

		};
	}
}
