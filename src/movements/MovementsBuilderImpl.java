package movements;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

import GameLogic.Block;
import GameLogic.Game;
import pair.Pair;

/**
 * this class implements the interface MovimentsBuilder and return the
 * implementation of Movements
 * 
 * @author Elisa Albertini
 *
 */
public class MovementsBuilderImpl implements MovementsBuilder {

	private Block piece;
	private Game game;
	private boolean isPiece = false;
	private boolean isGame = false;
	private boolean isBuilt = false;

	private static void check(boolean bool) {
		if (!bool)
			throw new IllegalStateException();
	}

	@Override
	public MovementsBuilder setPiece(Block piece) {
		check(!this.isBuilt);
		this.piece = piece;

		this.isPiece = true;
		return this;
	}

	@Override
	public MovementsBuilder setGame(Game game) {
		check(!this.isBuilt);
		this.game = game;
		this.isGame = true;
		return this;
	}

	@Override
	public Movements build() {
		check(this.isPiece);
		check(this.isGame);
		check(!this.isBuilt);

		return new Movements() {
			private int oldLeft;
			private int oldTop;
			private Pair<Integer, Integer> oldCenter;
			private Set<Pair<Integer, Integer>> oldCoordinates;
			private Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
			private int fixIfEmptyCol;
			private boolean isFixIfEmptyCol;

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
				System.out.println("dropdown");
				return this.dropDownWithControl();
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
			private void rotate(boolean isClockwise) {
				this.saveOldPieceFields();

				if (isClockwise)
					piece.getCoordinates()
							.forEach(coord -> this.newCoordinates
									.add(new Pair<>(coord.getY() + piece.getCenter().getX() - piece.getCenter().getY(),
											piece.getCenter().getX() + piece.getCenter().getY() - coord.getX())));
				else
					piece.getCoordinates()
							.forEach(coord -> this.newCoordinates
									.add(new Pair<>(piece.getCenter().getX() + piece.getCenter().getY() - coord.getY(),
											coord.getX() + piece.getCenter().getY() - piece.getCenter().getX())));
				//System.out.println("1) left" + game.getCurrent().getLeft());
				piece.setCoordinates(this.newCoordinates);
				this.newCoordinates.clear();	
				this.fixCoordinatesIfNecessary();
				//System.out.println("10) left" + game.getCurrent().getLeft());
				if (!game.isLegalPosition()) {
					this.fixLongPieceRotationIfPositionIsLegal(isClockwise);
					//System.out.println("11) left" + game.getCurrent().getLeft());
					if (!game.isLegalPosition())
						this.rollBack();
				}
			}

			/**
			 * this method fix coordinates under zero. it also fix the left and the center
			 * of the piece if it is necessary.
			 */
			private void fixUnderZero() {
				//System.out.println("4) left" + game.getCurrent().getLeft());
				int minX = piece.getCoordinates().stream().map(x -> x.getX()).min(Comparator.naturalOrder()).get();
				int minY = piece.getCoordinates().stream().map(x -> x.getY()).min(Comparator.naturalOrder()).get();
				int fixX;
				int fixY;

				if (minX < 0) {
					piece.setLeft(piece.getLeft() + minX);
					if (piece.getLeft() < 0) {
						piece.setLeft(0);
					}
					fixX = Math.abs(minX);
				} else
					fixX = 0;
				if (minY < 0) {
					fixY = Math.abs(minY);
				} else
					fixY = 0;

				if (fixX != 0 || fixY != 0) {
					piece.setCenter(new Pair<>(piece.getCenter().getX() + fixX, piece.getCenter().getY() + fixY));
					piece.getCoordinates().forEach(coord -> this.newCoordinates
							.add(new Pair<>(coord.getX() + fixX, coord.getY() + Math.abs(fixY))));
					piece.setCoordinates(this.newCoordinates);
					this.newCoordinates.clear();
				}
			}

			/**
			 * this method translate to left the piece in its imaginary creation square if
			 * there are some empty columns on the left
			 */
			private void fixEmptyColumns() {
				//System.out.println("6) left" + game.getCurrent().getLeft());
				int minY = piece.getCoordinates().stream().map(x -> x.getY()).min(Comparator.naturalOrder()).get();

				if (minY > 0) {
					this.usedFix(minY);
					piece.setCenter(new Pair<>(piece.getCenter().getX(), piece.getCenter().getY() - minY));
					piece.setLeft(piece.getLeft() + minY);
					piece.getCoordinates()
							.forEach(coord -> this.newCoordinates.add(new Pair<>(coord.getX(), coord.getY() - minY)));
					piece.setCoordinates(this.newCoordinates);
					this.newCoordinates.clear();
				} else
					this.isFixIfEmptyCol = false;
			}

			/**
			 * this method fix the left only if when the piece rotate it goes out of the
			 * playground.
			 */
			private void fixIfRotateOutOfThePlayground() {
				System.out.println("8) left" + game.getCurrent().getLeft());
				int maxY = piece.getCoordinates().stream().map(x -> x.getY()).max(Comparator.naturalOrder()).get();

				if (maxY + piece.getLeft() >= game.getYSize()) {
					int fix = maxY + piece.getLeft() - game.getYSize() + 1;
					piece.setLeft(piece.getLeft() - fix);
				}
			}

			/**
			 * this method fixes all problems the piece could have rotating, such as
			 * coordinates become negatives, or the piece is out from the playground. It
			 * translate all the coordinates of the pieces to the left in case the min Y of
			 * the coordinates is not 0 (to ensure a perfect movement)
			 */
			private void fixCoordinatesIfNecessary() {
				this.rollBackFix();
				//System.out.println("3) left" + game.getCurrent().getLeft());
				this.fixUnderZero();
				//System.out.println("5) left" + game.getCurrent().getLeft());
				this.fixEmptyColumns();
				//System.out.println("7) left" + game.getCurrent().getLeft());
				this.fixIfRotateOutOfThePlayground();
				//System.out.println("9) left" + game.getCurrent().getLeft());
			}

			/**
			 * @param direction this method translates the piece of a factor "direction"
			 */
			private void move(int direction) {
				this.saveOldPieceFields();
				piece.setLeft(piece.getLeft() + direction);

				if (!game.isLegalPosition())
					this.rollBack();
			}

			/**
			 * This method drop down of one position the piece.It sets the new top only if
			 * it is possible in the playground.
			 * 
			 * @return if the drop down is made.
			 */
			private boolean dropDownWithControl() {
				this.saveOldPieceFields();
				piece.setTop(piece.getTop() + 1);

				if (game.isLegalPosition())
					return true;
				else {
					this.rollBack();
					return false;
				}
			}

			private void saveOldPieceFields() {
				this.oldLeft = piece.getLeft();
				this.oldTop = piece.getTop();
				this.oldCenter = piece.getCenter();
				this.oldCoordinates = piece.getCoordinates();
			}

			private void rollBack() {
				piece.setLeft(this.oldLeft);
				piece.setTop(this.oldTop);
				piece.setCenter(this.oldCenter);
				piece.setCoordinates(this.oldCoordinates);
			}

			private void usedFix(int minY) {
				this.isFixIfEmptyCol = true;// if this correction change the left it must return to the old one at the second rotation
				this.fixIfEmptyCol = minY;
			}

			private void rollBackFix() {
				System.out.println("2) left" + game.getCurrent().getLeft());
				if (this.isFixIfEmptyCol)
					piece.setLeft(piece.getLeft() - this.fixIfEmptyCol);
			}
			
			private void fixLongPieceRotationIfPositionIsLegal(boolean isClockwise) {
				if(isClockwise) {
					int maxX = piece.getCoordinates().stream().map(x -> x.getX()).max(Comparator.naturalOrder()).get();
					piece.setTop(piece.getTop()-(maxX-piece.getCenter().getX()));
				}
				else {
					int minX = piece.getCoordinates().stream().map(x -> x.getX()).min(Comparator.naturalOrder()).get();
					piece.setTop(piece.getTop()-(piece.getCenter().getX()-minX));
				}
			}
		};
	}
}
