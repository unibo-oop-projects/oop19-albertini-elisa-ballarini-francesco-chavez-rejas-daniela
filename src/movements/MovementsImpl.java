package movements;

import java.util.*;
import GameLogic.*;
import pair.*;
import playController.*;

/**
 * This class implements the interface Moviments.
 *  
 * @author Elisa Albertini
 *
 */
public final class MovementsImpl implements Movements {

	private static final int MAX_SIZE_MATRIX = 3;// TODO//questo è parecchio brutto
	private final PlayController playController;

	public MovementsImpl(PlayController playController) {
		this.playController = playController;
	}

	// TODO//dovrebbero essere tutti final AHAHAHAHAHA
	// TODO//potrei fare che quelle per il rollback le creo direttamente dentro al
	// metodo e restano li, poi levo i metodi
	private int oldLeft;
	private int oldTop;
	private Pair<Integer, Integer> oldCenter;
	private Set<Pair<Integer, Integer>> oldCoordinates;
	// TODO//questi credo proprio di non riuscire a toglierli da qui
	private int emptyColFix;
	private int emptyColLeft;
	private boolean isFix = false;
	
	@Override
	public void rotateClockwise() {
		this.rotate(true);
	}

	@Override
	public void rotateCounterclockwise() {
		this.rotate(false);
	}

	@Override
	public void moveLeft() {
		this.move(-1);
	}

	@Override
	public void moveRight() {
		this.move(1);
	}

	@Override
	public boolean dropDown() {
		System.out.println("===========>"+this.playController.getGame().getCurrent().getCoordinates());
		//System.out.println(this.piece.getCenter());
		this.saveOldPieceFields();
		this.playController.getGame().getCurrent().setTop(this.playController.getGame().getCurrent().getTop() + 1);

		if (this.playController.getGame().isLegalPosition())
			return true;
		else {
			this.rollBack();
			return false;
		}
	}

	/**
	 * The algorithm used to rotate counterclockwise is: new_x= old_y + center_x -
	 * center_y; new_y = center_x + center_y - old_x. The algorithm used to rotate
	 * counterclockwise is: new_x = centre_x + centre_y - old_y; new_y = old_x +
	 * center_y - centre_x. The program control also the coordinates (x and y)
	 * doesn't became negative (in that case it fixes that). the program control
	 * piece doesn't move out of the right wall all the playground (in that case it
	 * fixes that).It sets the new coordinates only if it is possible in the
	 * playground.
	 * 
	 * @param isClockwise the program choose, according to the boolean, if rotates
	 *                    clockwise or counterclockwise.
	 */
	private void rotate(final boolean isClockwise) {
		//System.out.println("===========>>>>>>>>"+this.playController.getGame().getCurrent().getCoordinates());
		if(this.playController.getGame().getCurrent().getType() != Type.O) {//the O piece can't rotate!
//		System.out.println("ruota");
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		this.saveOldPieceFields();
		if (isClockwise)
			this.playController.getGame().getCurrent().getCoordinates()
					.forEach(coord -> newCoordinates.add(new Pair<>(
							coord.getY() + this.playController.getGame().getCurrent().getCenter().getX()
									- this.playController.getGame().getCurrent().getCenter().getY(),
							this.playController.getGame().getCurrent().getCenter().getX()
									+ this.playController.getGame().getCurrent().getCenter().getY() - coord.getX())));
		else
			this.playController.getGame().getCurrent().getCoordinates()
					.forEach(coord -> newCoordinates.add(new Pair<>(
							this.playController.getGame().getCurrent().getCenter().getX()
									+ this.playController.getGame().getCurrent().getCenter().getY() - coord.getY(),
							coord.getX() + this.playController.getGame().getCurrent().getCenter().getY()
									- this.playController.getGame().getCurrent().getCenter().getX())));
//		System.out.println("1) left e centro " + game.getCurrent().getLeft() + " " + game.getCurrent().getCenter());
//		System.out.println("1) centro e coordinate e top " + piece.getCenter() + " " + piece.getCoordinates() + " "
//				+ piece.getTop());
		this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
		this.fixCoordinatesIfNecessary();
//		System.out.println("11) left " + game.getCurrent().getLeft());
//		System.out.println("11) top " + game.getCurrent().getTop());
//		System.out.println("11) centro e coordinate e top " + piece.getCenter() + " " + piece.getCoordinates() + " "
//				+ piece.getTop());
		if (!this.playController.getGame().isLegalPosition()) {
	//		this.fixRotationToRight();
//			System.out.println("11) left " +this.playController.getGame().getCurrent().getLeft());
	//		this.fixNotLegal(isClockwise);
			final int replace = this.playController.getGame().getCurrent().getLeft();
			this.playController.getGame().getCurrent().setLeft(this.playController.getGame().getCurrent().getLeft()
					+ (this.playController.getGame().getCurrent().getCenter().getY()));//shift the piece to rigth
			if (!this.playController.getGame().isLegalPosition()) {
			//	this.playController.getGame().getCurrent().setLeft(this.oldLeft);//roll back left
				//TODO//il left calcolalo dentro all'opreazione
				this.playController.getGame().getCurrent().setLeft(replace);
				this.playController.getGame().getCurrent().setLeft(this.playController.getGame().getCurrent().getLeft()
						- (this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
								.max(Comparator.naturalOrder()).get()
								- this.playController.getGame().getCurrent().getCenter().getY()));//shift piece to left		
			}
				
	//		this.fixLongPieceRotationIfPositionIsLegalRight(isClockwise);
//			System.out.println("12) centro e coordinate e top " + this.playController.getGame().getCurrent().getCenter() + " " + this.playController.getGame().getCurrent().getCoordinates() + " "
//					+this.playController.getGame().getCurrent().getTop());
//			System.out.println("11) left " +this.playController.getGame().getCurrent().getLeft());
			if (!this.playController.getGame().isLegalPosition()) {
//				System.out.println(
//						"12) left e centro " + game.getCurrent().getLeft() + " " + game.getCurrent().getCenter());
//				System.out.println("13) centro e coordinate e top " + piece.getCenter() + " " + piece.getCoordinates()
//						+ " " + piece.getTop());
				this.rollBack();
			}
		}
//		System.out.println("14) centro e coordinate e top" + piece.getCenter() + " " + piece.getCoordinates() + " "
//				+ piece.getTop());
//		System.out.println("13) left e centro " + game.getCurrent().getLeft() + " " + game.getCurrent().getCenter()
//				+ " " + game.getCurrent().getCoordinates());
//		System.out.println("13) top e centro " + game.getCurrent().getTop() + " " + game.getCurrent().getCenter() + " "
//				+ game.getCurrent().getCoordinates());
		}
	}

	/**
	 * This method fixes coordinates under zero. It also fixes the left and the center
	 * of the piece if it is necessary.
	 */
	private void fixUnderZero() {
		/*System.out.println("4) centro e coordinate e top " + piece.getCenter() + " " + piece.getCoordinates() + " "
				+ piece.getTop());
		System.out.println("4) left " + game.getCurrent().getLeft());
		System.out.println("4) top " + game.getCurrent().getTop());*/
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		final int minX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
				.min(Comparator.naturalOrder()).get();
		final int minY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.min(Comparator.naturalOrder()).get();
		final int fixX;
		final int fixY;

		if (minX < 0) {
			// TODO questo da un sacco di fastidio ma non so a cosa serviva
			/* piece.setTop(piece.getTop()-minX); */ // TODO logicamete non credo che questa parte serva... le coord
														// sono sistemate nella matrice
			if (this.playController.getGame().getCurrent().getTop() < 0)
				this.playController.getGame().getCurrent().setTop(0);
			fixX = Math.abs(minX);
		} else
			fixX = 0;
		if (minY < 0) {
			/* piece.setLeft(piece.getLeft() - minY); */// TODO non credo che serva, le coord sono sistemate nella loro
														// matrice
			if (this.playController.getGame().getCurrent().getLeft() < 0) {
				this.playController.getGame().getCurrent().setLeft(0);
			}
			fixY = Math.abs(minY);
		} else
			fixY = 0;

		if (fixX != 0 || fixY != 0) {
			this.playController.getGame().getCurrent()
					.setCenter(new Pair<>(this.playController.getGame().getCurrent().getCenter().getX() + fixX,
							this.playController.getGame().getCurrent().getCenter().getY() + fixY));
			this.playController.getGame().getCurrent().getCoordinates().forEach(
					coord -> newCoordinates.add(new Pair<>(coord.getX() + fixX, coord.getY() + Math.abs(fixY))));
			this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
			// this.newCoordinates.clear();
		}
	}

	/**
	 * This method translates to left the piece in its "matrix" if
	 * there are some empty columns on the left.
	 */
	private void fixEmptyColumns() {
		/*System.out.println("8) centro e coordinate e top " + piece.getCenter() + " " + piece.getCoordinates() + " "
				+ piece.getTop());
		System.out.println("8) left " + game.getCurrent().getLeft());
		System.out.println("8) top " + game.getCurrent().getTop());*/
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		final int minY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.min(Comparator.naturalOrder()).get();

		if (minY > 0) {
			this.usedFixEmptyCol(minY);
			this.playController.getGame().getCurrent()
					.setCenter(new Pair<>(this.playController.getGame().getCurrent().getCenter().getX(),
							this.playController.getGame().getCurrent().getCenter().getY() - minY));
			this.playController.getGame().getCurrent()
					.setLeft(this.playController.getGame().getCurrent().getLeft() + minY);
			this.playController.getGame().getCurrent().getCoordinates()
					.forEach(coord -> newCoordinates.add(new Pair<>(coord.getX(), coord.getY() - minY)));
			this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
			// this.newCoordinates.clear();
		} else
			this.isFix = false;
	}

	/**
	 * This method fixes the left only if when the
	 * piece rotates out of the
	 * playground.
	 */
	private void fixIfRotateOutOfThePlayground() {
		/*System.out.println("10) centro e coordinate e top " + this.playController.getGame().getCurrent().getCenter()
				+ " " + this.playController.getGame().getCurrent().getCoordinates() + " "
				+ this.playController.getGame().getCurrent().getTop());
		System.out.println("10) left " + game.getCurrent().getLeft());
		System.out.println("10) top " + game.getCurrent().getTop());*/
		final int maxY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.max(Comparator.naturalOrder()).get();

		if (maxY + this.playController.getGame().getCurrent().getLeft() >= this.playController.getGame().getYSize()) {
			int fix = (maxY + this.playController.getGame().getCurrent().getLeft())
					- this.playController.getGame().getYSize() + 1;
			this.playController.getGame().getCurrent()
					.setLeft(this.playController.getGame().getCurrent().getLeft() - fix);
		}
	}

	/**
	 * this methods saves all the parameters useful to roll back the fix.
	 *             If the fix is not rolled back the
	 *             piece starts move left when
	 *             he continues rotate.
	 *             
	 * @param minY (the corrective factor used in the fix)
	 */
	private void usedFixEmptyCol(final int minY) {
		this.isFix = true;// if this correction change the left it must return to the old one at the
							// second rotation
		this.emptyColLeft = this.playController.getGame().getCurrent().getLeft();
		this.emptyColFix = minY;
		//this.emptyColLeft = this.playController.getGame().getCurrent().getLeft();
	}

	/*
	 * This method rolls back the fix for the empty columns so the
	 * piece doesn't translate to left when
	 * it rotates.
	 */
	private void rollBackFixEmptyCol() {
		/*System.out.println("2) centro e coordinate e top " + this.playController.getGame().getCurrent().getCenter()
				+ " " + this.playController.getGame().getCurrent().getCoordinates() + " "
				+ this.playController.getGame().getCurrent().getTop());
		System.out.println("2) left" + game.getCurrent().getLeft());
		System.out.println("2) top " + game.getCurrent().getTop());*/
		if (this.isFix) {
			final int fix;
			if (this.emptyColLeft - this.playController.getGame().getCurrent().getLeft() > 0) {
				fix = this.emptyColFix - (this.emptyColLeft - this.playController.getGame().getCurrent().getLeft());
			} else {
				fix = this.emptyColFix;
			}
			if(fix>0)//left can't be lowered
			this.playController.getGame().getCurrent()
					.setLeft(this.playController.getGame().getCurrent().getLeft() - fix);
		}
	}

	//TODO perchè ci sono praticamente due metodi che fanno la stessa dannata cosa?!?!
	/**
	 * This method fixes the rotation if the isLegal method says it can't move, but he
	 * actually can. In fact, in particular case, the
	 * piece has just not enough space to
	 * rotate. so this method translate the
	 * piece so it can move.
	 * 
	 * @param isClockwise
	 */
	private void fixNotLegal(final boolean isClockwise) {
		if (isClockwise) {
			final int maxX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
					.max(Comparator.naturalOrder()).get();
			this.playController.getGame().getCurrent().setLeft(this.playController.getGame().getCurrent().getLeft()
					+ (maxX - this.playController.getGame().getCurrent().getCenter().getX()));
		} else {
			final int minX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
					.min(Comparator.naturalOrder()).get();
			this.playController.getGame().getCurrent().setLeft(this.playController.getGame().getCurrent().getLeft()
					+ (this.playController.getGame().getCurrent().getCenter().getX() - minX));
		}//prova a portare come fix tutta la parentesi (così gli metti tu il segno che vuoi
	}
	
	private void fixLongPieceRotationIfPositionIsLegalRight(final boolean isClockwise) {
		if (!isClockwise) {
			final int maxX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
					.max(Comparator.naturalOrder()).get();
			this.playController.getGame().getCurrent().setLeft(this.playController.getGame().getCurrent().getLeft()
					- (maxX - this.playController.getGame().getCurrent().getCenter().getX()));
		} else {
			final int minX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
					.min(Comparator.naturalOrder()).get();
			this.playController.getGame().getCurrent().setLeft(this.playController.getGame().getCurrent().getLeft()
					- (this.playController.getGame().getCurrent().getCenter().getX() - minX));
		}
	}

	/**
	 * This method fixes coordinates out of the "matrix" of the piece.
	 */
	private void fixCoordinatesOverSize() {
		/*System.out.println("6) left " + game.getCurrent().getLeft());
		System.out.println("6) top " + game.getCurrent().getTop());*/
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		final int maxX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
				.max(Comparator.naturalOrder()).get();
		final int maxY =
				this.playController.getGame().getCurrent().getCoordinates().stream().map(x ->
		 x.getY()).max(Comparator.naturalOrder()).get();
		final int fixX;
		final int fixY;

		if (maxX > MAX_SIZE_MATRIX) {
			fixX = maxX - MAX_SIZE_MATRIX;
			/*
			 * this.piece.setTop(this.playController.getGame
			 * ().getCurrent().getTop() - fixX);
			 * if(this.piece.getTop() < 0)
			 * this.piece.setTop(0);
			 */
		} else
			fixX = 0;
		
		if(maxY > MAX_SIZE_MATRIX)
			fixY = maxY - MAX_SIZE_MATRIX;
		else
			fixY = 0;
		/*
		 * if(maxY > MAX_SIZE_MATRIX) { fixY = maxY-MAX_SIZE_MATRIX;
		 * this.piece.setLeft(piece.getLeft() - fixX);
		 * if(piece.getLeft() < 0) piece.setLeft(0); }else fixY = 0;
		 */

		if (fixX != 0 ||fixY != 0 ) {
			this.playController.getGame().getCurrent()
					.setCenter(new Pair<>(this.playController.getGame().getCurrent().getCenter().getX() - fixX,
							this.playController.getGame().getCurrent().getCenter().getY()- fixY));
			this.playController.getGame().getCurrent().getCoordinates().forEach(
					coord -> newCoordinates.add(new Pair<>(coord.getX() - fixX, coord.getY() - fixY /*- Math.abs(fixY)*/)));
			this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
			// this.newCoordinates.clear();
		}
		//System.out.println("6) top " + game.getCurrent().getTop());

	}

	/**
	 * This method translates the piece in the case it is adhering to dead piece on the right can't
	 * rotate. 
	 */
	/*private void fixRotationToRight() {
		final int maxY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.max(Comparator.naturalOrder()).get();
		final int minY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.min(Comparator.naturalOrder()).get();

		if (maxY - this.playController.getGame().getCurrent().getCenter().getY() > this.playController.getGame()
				.getCurrent().getCenter().getY() - minY) {
			this.playController.getGame().getCurrent().setLeft(this.playController.getGame().getCurrent().getLeft()
					- (maxY - this.playController.getGame().getCurrent().getCenter().getY()));
		} else {
			this.playController.getGame().getCurrent().setLeft(this.playController.getGame().getCurrent().getLeft()
					- (this.playController.getGame().getCurrent().getCenter().getY() - minY));
		}
		

	}*/

	/**
	 * This method fixes all problems the piece could have rotating, such as
	 * coordinates become negatives, the piece is out from the playground or the piece come out from its own "matrix".
	 */
	private void fixCoordinatesIfNecessary() {
		//System.out.println("1) left " + this.playController.getGame().getCurrent().getLeft());
		this.rollBackFixEmptyCol();
		/*System.out.println("3) centro e coordinate e top " + piece.getCenter() + " " + piece.getCoordinates() + " "
				+ piece.getTop());*/
		//System.out.println("3) left " + this.playController.getGame().getCurrent().getLeft());
		/*System.out.println("3) top " + game.getCurrent().getTop());*/
		this.fixUnderZero();
		/*System.out.println("5) centro e coordinate e top " + piece.getCenter() + " " + piece.getCoordinates() + " "
				+ piece.getTop());*/
		//System.out.println("5) left " + this.playController.getGame().getCurrent().getLeft());
		/*System.out.println("5) top " + game.getCurrent().getTop());*/
		this.fixCoordinatesOverSize();
		//System.out.println("7) left " + this.playController.getGame().getCurrent().getLeft());
		/*System.out.println("7) top " + game.getCurrent().getTop());*/
		this.fixEmptyColumns();
		/*System.out.println("9) centro e coordinate e top " + piece.getCenter() + " " + piece.getCoordinates() + " "
				+ piece.getTop());*/
		//System.out.println("9) left " + this.playController.getGame().getCurrent().getLeft());
		/*System.out.println("7) top " + game.getCurrent().getTop());*/
		this.fixIfRotateOutOfThePlayground();
		/*System.out.println("11) centro e coordinate e top " + piece.getCenter() + " " + piece.getCoordinates() + " "
				+ piece.getTop());*/
		//System.out.println("11) left" + this.playController.getGame().getCurrent().getLeft());
	}

	/**
	 * This method shifts the piece of a factor "direction".
	 * @param direction: the factor of translation
	 */
	private void move(final int direction) {
		this.saveOldPieceFields();
		this.playController.getGame().getCurrent()
				.setLeft(this.playController.getGame().getCurrent().getLeft() + direction);

		if (!this.playController.getGame().isLegalPosition())
			this.rollBack();
	}

	/**
	 * This method saves all the fields of the piece in case the movement applied on it are not allowed.
	 */
	private void saveOldPieceFields() {
		this.oldLeft = this.playController.getGame().getCurrent().getLeft();
		this.oldTop = this.playController.getGame().getCurrent().getTop();
		this.oldCenter = this.playController.getGame().getCurrent().getCenter();
		this.oldCoordinates = this.playController.getGame().getCurrent().getCoordinates();
	}

	/**
	 * This method rolls back the piece in case it couldn't be moved the way was moved.
	 */
	private void rollBack() {
		this.playController.getGame().getCurrent().setLeft(this.oldLeft);
		this.playController.getGame().getCurrent().setTop(this.oldTop);
		this.playController.getGame().getCurrent().setCenter(this.oldCenter);
		this.playController.getGame().getCurrent().setCoordinates(this.oldCoordinates);
	}
}
