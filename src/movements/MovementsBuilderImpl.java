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
public final class MovementsBuilderImpl implements MovementsBuilder {

	private static final int MAX_SIZE_MATRIX = 3;//TODO//questo è parecchio brutto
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
		this.isBuilt = true;

		return new Movements() {
			//TODO//dovrebbero essere tutti final AHAHAHAHAHA
			//TODO//potrei fare che quelle per il rollback le creo direttamente dentro al metodo e restano li, poi levo i metodi
			private int oldLeft;
			private int oldTop;
			private Pair<Integer, Integer> oldCenter;
			private Set<Pair<Integer, Integer>> oldCoordinates;
			//TODO//questi credo proprio di non riuscire a toglierli da qui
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
				//System.out.println("ruota");
				Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
				this.saveOldPieceFields();

				if (isClockwise)
					piece.getCoordinates()
							.forEach(coord -> newCoordinates
									.add(new Pair<>(coord.getY() + piece.getCenter().getX() - piece.getCenter().getY(),
											piece.getCenter().getX() + piece.getCenter().getY() - coord.getX())));
				else
					piece.getCoordinates()
							.forEach(coord -> newCoordinates
									.add(new Pair<>(piece.getCenter().getX() + piece.getCenter().getY() - coord.getY(),
											coord.getX() + piece.getCenter().getY() - piece.getCenter().getX())));
				//System.out.println("1) left e centro " + game.getCurrent().getLeft()+" "+game.getCurrent().getCenter());
				//System.out.println("1) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				piece.setCoordinates(newCoordinates);
				//this.newCoordinates.clear();	
				this.fixCoordinatesIfNecessary();
				//System.out.println("11) left " + game.getCurrent().getLeft());
				//System.out.println("11) top " + game.getCurrent().getTop());
				//System.out.println("11) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				if (!game.isLegalPosition()) {
					this.fixRotationToRight();
					this.fixLongPieceRotationIfPositionIsLegal(isClockwise);
					//System.out.println("12) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				//System.out.println("11) left " + game.getCurrent().getLeft());
					if (!game.isLegalPosition()) {
						//System.out.println("12) left e centro " + game.getCurrent().getLeft()+" "+game.getCurrent().getCenter());
						//System.out.println("13) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
						this.rollBack();
						}
				}
				//System.out.println("14) centro e coordinate e top" + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				//System.out.println("13) left e centro " + game.getCurrent().getLeft()+" "+game.getCurrent().getCenter()+" "+game.getCurrent().getCoordinates());
				//System.out.println("13) top e centro " + game.getCurrent().getTop()+" "+game.getCurrent().getCenter()+" "+game.getCurrent().getCoordinates());
			}

			/**
			 * this method fix coordinates under zero. it also fix the left and the center
			 * of the piece if it is necessary.
			 */
			private void fixUnderZero() {
				//System.out.println("4) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				//System.out.println("4) left " + game.getCurrent().getLeft());
				//System.out.println("4) top " + game.getCurrent().getTop());
				Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
				int minX = piece.getCoordinates().stream().map(x -> x.getX()).min(Comparator.naturalOrder()).get();
				int minY = piece.getCoordinates().stream().map(x -> x.getY()).min(Comparator.naturalOrder()).get();
				int fixX;
				int fixY;

				if (minX < 0) {
					//TODO questo da un sacco di fastidio ma non so a cosa serviva
					/*piece.setTop(piece.getTop()-minX);*/ //TODO logicamete non credo che questa parte serva... le coord sono sistemate nella matrice
					if(piece.getTop() < 0)
						piece.setTop(0);
					fixX = Math.abs(minX);
				} else
					fixX = 0;
				if (minY < 0) {
					/*piece.setLeft(piece.getLeft() - minY);*///TODO non credo che serva, le coord sono sistemate nella loro matrice
					if (piece.getLeft() < 0) {
						piece.setLeft(0);
					}
					fixY = Math.abs(minY);
				} else
					fixY = 0;

				if (fixX != 0 || fixY != 0) {
					piece.setCenter(new Pair<>(piece.getCenter().getX() + fixX, piece.getCenter().getY() + fixY));
					piece.getCoordinates().forEach(coord -> newCoordinates
							.add(new Pair<>(coord.getX() + fixX, coord.getY() + Math.abs(fixY))));
					piece.setCoordinates(newCoordinates);
					//this.newCoordinates.clear();
				}
			}

			/**
			 * this method translate to left the piece in its imaginary creation square if
			 * there are some empty columns on the left
			 */
			private void fixEmptyColumns() {
				//System.out.println("8) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				//System.out.println("8) left " + game.getCurrent().getLeft());
				//System.out.println("8) top " + game.getCurrent().getTop());
				Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
				int minY = piece.getCoordinates().stream().map(x -> x.getY()).min(Comparator.naturalOrder()).get();

				if (minY > 0) {
					this.usedFixEmptyCol(minY);
					piece.setCenter(new Pair<>(piece.getCenter().getX(), piece.getCenter().getY() - minY));
					piece.setLeft(piece.getLeft() + minY);
					piece.getCoordinates()
							.forEach(coord -> newCoordinates.add(new Pair<>(coord.getX(), coord.getY() - minY)));
					piece.setCoordinates(newCoordinates);
					//this.newCoordinates.clear();
				} else
					this.isFix = false;
			}

			/**
			 * this method fix the left only if when the piece rotate it goes out of the
			 * playground.
			 */
			private void fixIfRotateOutOfThePlayground() {
				//System.out.println("10) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				//System.out.println("10) left " + game.getCurrent().getLeft());
				//System.out.println("10) top " + game.getCurrent().getTop());
				int maxY = piece.getCoordinates().stream().map(x -> x.getY()).max(Comparator.naturalOrder()).get();

				if (maxY + piece.getLeft() >= game.getYSize()) {
					int fix = (maxY + piece.getLeft()) - game.getYSize() + 1;
					piece.setLeft(piece.getLeft() - fix);
				}
			}
			
			/**
			 * @param minY (the corrective factor used in the fix)
			 * 
			 * this methods save all the parametres useful to roll back the fix. 
			 * If the fix is not rolled back the piece start move feft when he continues rotate
			 */
			private void usedFixEmptyCol(int minY) {
				this.isFix = true;// if this correction change the left it must return to the old one at the second rotation
				this.emptyColFix = minY;
				this.emptyColLeft = piece.getLeft();
			}

			/*
			 * this method, roll back the fix for the empty colum so the piece doesn't translate to left when rotates
			 */
			private void rollBackFixEmptyCol() {
				//System.out.println("2) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates() +" "+piece.getTop());
				//System.out.println("2) left" + game.getCurrent().getLeft());
				//System.out.println("2) top " + game.getCurrent().getTop());
				if (this.isFix) {
					int fix;
					if(this.emptyColLeft-piece.getLeft()>0) {
						fix = this.emptyColFix-(this.emptyColLeft-piece.getLeft());
					}else {
						fix = this.emptyColFix;
					}
					piece.setLeft(piece.getLeft() - fix);}
			}
			
			/**
			 * this method fix the rotation if the isLegal method says it can't move, but he actually can.
			 * In fact, in particular case, the piece has just not enough space to rotate. so this method translate the piece so it
			 * can move.
			 * @param isClockwise
			 */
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
			
			/* questa versione funziona. ma controlla solo che le x non vadano oltre 3
			 */
			/**
			 * this method fix x coordinates goes undre MAX_SIZE_MATRIX
			 */
			private void fixCoordinatesOverSize() {
				//System.out.println("6) left " + game.getCurrent().getLeft());
				//System.out.println("6) top " + game.getCurrent().getTop());
				Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
				int maxX = piece.getCoordinates().stream().map(x -> x.getX()).max(Comparator.naturalOrder()).get();
				//int maxY = piece.getCoordinates().stream().map(x -> x.getY()).max(Comparator.naturalOrder()).get();
				int fixX;
				//int fixY;
				
				if(maxX > MAX_SIZE_MATRIX) { 
					fixX = maxX-MAX_SIZE_MATRIX;
					/*piece.setTop(piece.getTop() - fixX);
					if(piece.getTop() < 0)
						piece.setTop(0);*/
				}else
					fixX = 0;
				/*if(maxY > MAX_SIZE_MATRIX) {
					fixY = maxY-MAX_SIZE_MATRIX;
				piece.setLeft(piece.getLeft() - fixX);
				if(piece.getLeft() < 0)
					piece.setLeft(0);
				}else fixY = 0;*/
				
				if(fixX != 0/*||fixY != 0*/) {
					piece.setCenter(new Pair<>(piece.getCenter().getX() - fixX, piece.getCenter().getY()/* - fixY*/));
					piece.getCoordinates().forEach(coord -> newCoordinates
							.add(new Pair<>(coord.getX() - fixX, coord.getY() /*- Math.abs(fixY)*/)));
					piece.setCoordinates(newCoordinates);
					//this.newCoordinates.clear();
				}
				//System.out.println("6) top " + game.getCurrent().getTop());
				
			}
			
			/**
			 * sometimes the piece that are adhering to dead piece on the right can't rotate. So this method translate them so they could.
			 */
			private void fixRotationToRight() {
				int maxY = piece.getCoordinates().stream().map(x -> x.getY()).max(Comparator.naturalOrder()).get();
				int minY = piece.getCoordinates().stream().map(x -> x.getY()).min(Comparator.naturalOrder()).get();
				
				if(maxY-piece.getCenter().getY() > piece.getCenter().getY() - minY) {
					piece.setLeft(piece.getLeft()- (maxY-piece.getCenter().getY()));
				}else {
					piece.setLeft(piece.getLeft()-(piece.getCenter().getY() - minY));
				}
				
			}

			/**
			 * this method fixes all problems the piece could have rotating, such as
			 * coordinates become negatives, or the piece is out from the playground. It
			 * translate all the coordinates of the pieces to the left in case the min Y of
			 * the coordinates is not 0 (to ensure a perfect movement)
			 */
			private void fixCoordinatesIfNecessary() {
				this.rollBackFixEmptyCol();
				//System.out.println("3) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				//System.out.println("3) left " + game.getCurrent().getLeft());
				//System.out.println("3) top " + game.getCurrent().getTop());
				this.fixUnderZero();
				//System.out.println("5) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				//System.out.println("5) left " + game.getCurrent().getLeft());
				//System.out.println("5) top " + game.getCurrent().getTop());
				this.fixCoordinatesOverSize();
				//System.out.println("7) left " + game.getCurrent().getLeft());
				//System.out.println("7) top " + game.getCurrent().getTop());
				this.fixEmptyColumns();
				//System.out.println("9) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				//System.out.println("9) left " + game.getCurrent().getLeft());
				//System.out.println("7) top " + game.getCurrent().getTop());
				this.fixIfRotateOutOfThePlayground();
				//System.out.println("11) centro e coordinate e top " + piece.getCenter()+" "+piece.getCoordinates()+" "+piece.getTop());
				//System.out.println("11) left" + game.getCurrent().getLeft());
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

			@Override
			public void setPiece(Block newPiece) {
				piece = newPiece;
			}
		};
	}
}
