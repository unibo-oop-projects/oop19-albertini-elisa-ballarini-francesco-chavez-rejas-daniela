package movements;

import java.util.*;
import GameLogic.*;
import pair.*;
import playController.*;

/**
 * This class implements the interface Movements.
 */
public final class MovementsImpl implements Movements {

	private final PlayController playController;

	public MovementsImpl(PlayController playController) {
		this.playController = playController;
	}

	private int emptyColFix;
	private int emptyColLeft;
	private boolean isFix = false;
	private Block emptyColPiece; 
	
	@Override
	public final void rotateClockwise() {
		this.rotate(true);
	}

	@Override
	public final void rotateCounterclockwise() {
		this.rotate(false);
	}

	@Override
	public final void moveLeft() {
		this.move(-1);
	}

	@Override
	public final void moveRight() {
		this.move(1);
	}

	@Override
	public final boolean dropDown() {
		//in case the movement is not legal
		final int oldTop = this.playController.getGame().getCurrent().getTop();
		this.playController.getGame().getCurrent().setTop(this.playController.getGame().getCurrent().getTop() + 1);

		if (this.playController.getGame().isCurrentLegal())
			return true;
		else {
			this.playController.getGame().getCurrent().setTop(oldTop);//in this case I roll back
			return false;
		}
	}

	/**
	 * The algorithm used to rotate clockwise is: new_x= old_y + center_x -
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
	private final void rotate(boolean isClockwise) {	
		if(this.playController.getGame().getCurrent().getType() != Type.O) {//the O piece can't rotate!
			//in case movement is not legal
			final int oldLeft = this.playController.getGame().getCurrent().getLeft();
			final int oldTop = this.playController.getGame().getCurrent().getTop();
			final Pair<Integer, Integer> oldCenter = this.playController.getGame().getCurrent().getCenter();
			final Set<Pair<Integer, Integer>> oldCoordinates = this.playController.getGame().getCurrent().getCoordinates();
			final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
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
	
			this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
			this.fixCoordinatesIfNecessary();			
			if (!this.playController.getGame().isCurrentLegal())
				this.fixRotationOrizontalCase(isClockwise);			
			if (!this.playController.getGame().isCurrentLegal()) {
				this.fixRotationVertivalCase();
			}			
			if (!this.playController.getGame().isCurrentLegal()) {//in this case I roll back
				this.playController.getGame().getCurrent().setLeft(oldLeft);
				this.playController.getGame().getCurrent().setTop(oldTop);
				this.playController.getGame().getCurrent().setCenter(oldCenter);
				this.playController.getGame().getCurrent().setCoordinates(oldCoordinates);
			}
		}
	}
	
	/**
	 * this method fix the rotation if the isLegal method says it can't move, but he actually can.
	 * In fact, in particular case, the piece has just not enough space to rotate. so this method translate the piece so it
	 * can move.
	 * @param isClockwise, used to calculate the fix
	 */
	private final void fixRotationOrizontalCase(boolean isClockwise) {
		if (isClockwise) {
			int maxX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
					.max(Comparator.naturalOrder()).get();
			this.playController.getGame().getCurrent().setTop(this.playController.getGame().getCurrent().getTop()
					- (maxX - this.playController.getGame().getCurrent().getCenter().getX()));
		} else {
			int minX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
					.min(Comparator.naturalOrder()).get();
			this.playController.getGame().getCurrent().setTop(this.playController.getGame().getCurrent().getTop()
					- (this.playController.getGame().getCurrent().getCenter().getX() - minX));
		}
	}
	

	/**
	 * this method fix the rotation if the isLegal method says it can't move, but he actually can.
	 * In fact, in particular case, the piece has just not enough space to rotate. so this method translate the piece so it
	 * can move. This method test two different case (to the left and to the right)
	 * @param isClockwise
	 */
	private final void fixRotationVertivalCase() {
		final int replaceLeft = this.playController.getGame().getCurrent().getLeft();
		this.playController.getGame().getCurrent().setLeft(this.playController.getGame().getCurrent().getLeft()
				+ (this.playController.getGame().getCurrent().getCenter().getY()));// shift the piece to rigth
		if (!this.playController.getGame().isCurrentLegal()) {
			this.playController.getGame().getCurrent().setLeft(replaceLeft);// roll back
			this.playController.getGame().getCurrent().setLeft(
					this.playController.getGame().getCurrent().getLeft() - (this.playController.getGame().getCurrent()
							.getCoordinates().stream().map(x -> x.getY()).max(Comparator.naturalOrder()).get()
							- this.playController.getGame().getCurrent().getCenter().getY()));// shift piece to left
		}
	}
	

	/**
	 * This method fixes coordinates under zero. It also fixes the left and the center
	 * of the piece if it is necessary.
	 */
	private final void fixUnderZero() {
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		final int minX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
				.min(Comparator.naturalOrder()).get();
		final int minY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.min(Comparator.naturalOrder()).get();
		final int fixX;
		final int fixY;

		if (minX < 0) {
			if (this.playController.getGame().getCurrent().getTop() < 0)
				this.playController.getGame().getCurrent().setTop(0);
			fixX = Math.abs(minX);
		} else
			fixX = 0;
		if (minY < 0) {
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
		}
	}

	/**
	 * This method translates to left the piece in its "matrix" if
	 * there are some empty columns on the left.
	 */
	private final void fixEmptyColumns() {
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
		} else
			this.isFix = false;
	}

	/**
	 * This method translates to left the piece in its "matrix" if
	 * there are some empty row on the left.
	 */
	private final void fixEmptyRows() {
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		final int minX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
				.min(Comparator.naturalOrder()).get();

		if (minX > 0) {
			this.usedFixEmptyCol(minX);
			this.playController.getGame().getCurrent()
					.setCenter(new Pair<>(this.playController.getGame().getCurrent().getCenter().getX()- minX,
							this.playController.getGame().getCurrent().getCenter().getY()));
			this.playController.getGame().getCurrent().getCoordinates()
					.forEach(coord -> newCoordinates.add(new Pair<>(coord.getX()- minX, coord.getY())));
			this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
		} else
			this.isFix = false;
	}

	
	/**
	 * This method fixes the left only if when the
	 * piece rotates out of the
	 * playground.
	 */
	private final void fixIfRotateOutOfThePlayground() {
		final int maxY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.max(Comparator.naturalOrder()).get();
		if (maxY + this.playController.getGame().getCurrent().getLeft() >= Board.rowLength) {
			int fix = (maxY + this.playController.getGame().getCurrent().getLeft())
					- Board.rowLength + 1;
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
	private final void usedFixEmptyCol(final int minY) {
		this.isFix = true;// if this correction change the left it must return to the old one at the
							// second rotation
		this.emptyColLeft = this.playController.getGame().getCurrent().getLeft();
		this.emptyColFix = minY;
		this.emptyColPiece = this.playController.getGame().getCurrent();
	}

	/*
	 * This method rolls back the fix for the empty columns so the
	 * piece doesn't translate to left when
	 * it rotates.
	 */
	private final void rollBackFixEmptyCol() {
		if (this.isFix && this.emptyColPiece.equals(this.playController.getGame().getCurrent())) {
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
		this.isFix = false;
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
	/*private void fixNotLegal(final boolean isClockwise) {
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
	}*/

	/**
	 * This method fixes coordinates out of the "matrix" of the piece.
	 */
	private final void fixCoordinatesOverSize() {
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		final int maxX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
				.max(Comparator.naturalOrder()).get();
		final int maxY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.max(Comparator.naturalOrder()).get();
		final int fixX;
		final int fixY;

		if (maxX > (Block.matrixDimension - 1))
			fixX = maxX - (Block.matrixDimension - 1);
		else
			fixX = 0;

		if (maxY > (Block.matrixDimension - 1))
			fixY = maxY - (Block.matrixDimension - 1);
		else
			fixY = 0;
		if (fixX != 0 ||fixY != 0 ) {
			this.playController.getGame().getCurrent()
					.setCenter(new Pair<>(this.playController.getGame().getCurrent().getCenter().getX() - fixX,
							this.playController.getGame().getCurrent().getCenter().getY()- fixY));
			this.playController.getGame().getCurrent().getCoordinates().forEach(
					coord -> newCoordinates.add(new Pair<>(coord.getX() - fixX, coord.getY() - fixY /*- Math.abs(fixY)*/)));
			this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
		}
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
	private final void fixCoordinatesIfNecessary() {
		this.rollBackFixEmptyCol();
		this.fixUnderZero();
		this.fixEmptyColumns();
		this.fixIfRotateOutOfThePlayground();
		this.fixCoordinatesOverSize();
	}

	/**
	 * This method shifts the piece of a factor "direction".
	 * @param direction: the factor of translation
	 */
	private final void move(final int direction) {

		final int oldLeft = this.playController.getGame().getCurrent().getLeft();//in case the movement is not legal
		this.playController.getGame().getCurrent()
				.setLeft(this.playController.getGame().getCurrent().getLeft() + direction);

		if (!this.playController.getGame().isCurrentLegal())
			this.playController.getGame().getCurrent().setLeft(oldLeft);//in this case I roll back
	}

	/**
	 * This method saves all the fields of the piece in case the movement applied on it are not allowed.
	 */
	/*private void saveOldPieceFields() {
		this.oldLeft = this.playController.getGame().getCurrent().getLeft();
		this.oldTop = this.playController.getGame().getCurrent().getTop();
		this.oldCenter = this.playController.getGame().getCurrent().getCenter();
		this.oldCoordinates = this.playController.getGame().getCurrent().getCoordinates();
	}*/

	/**
	 * This method rolls back the piece in case it couldn't be moved the way was moved.
	 */
	/*private void rollBack() {
		this.playController.getGame().getCurrent().setLeft(this.oldLeft);
		this.playController.getGame().getCurrent().setTop(this.oldTop);
		this.playController.getGame().getCurrent().setCenter(this.oldCenter);
		this.playController.getGame().getCurrent().setCoordinates(this.oldCoordinates);
	}*/
}
