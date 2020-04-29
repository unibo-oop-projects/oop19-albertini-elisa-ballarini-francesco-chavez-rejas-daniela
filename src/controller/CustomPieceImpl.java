package controller;

import java.awt.Color;
import java.util.HashSet;
import java.util.Set;

import controllerManager.ControllerManager;
import view.ViewCustomPiece;
import view.ViewCustomPieceImpl;
import model.CostumPieceModel;
import model.CustomPieceModelImpl;
import pair.Pair;

public class CustomPieceImpl extends AbstractController implements ControllerCustomPiece {

	private ViewCustomPiece customView;
	private CostumPieceModel customModel;
	private final ControllerManager manager;
	
	public CustomPieceImpl(ControllerManager controllerManager) {
		super(controllerManager);
		this.customModel = new CustomPieceModelImpl();
		this.customView = new ViewCustomPieceImpl(this);
		this.manager = controllerManager;
	}

	@Override
	public void createView() {
		System.out.println("update: sostituisco con custom view");
		super.updateViewManager(this.customView);
	}

	@Override
	public void setCurrentColor(Color newColor) {
		if(!this.customModel.getCurrentColor().equals(newColor)) {
			this.customModel.setColor(newColor);
		}
	}

	@Override
	public void hit(Pair<Integer, Integer> hitSquare) {
		if(this.customModel.getHitSquares().contains(hitSquare)) {
			this.customModel.delete(hitSquare);
		}else {
			this.customModel.add(hitSquare);
		}
	}

//	JSON VERSION
	@Override
	public void saveAttempt() {
		if (this.isTypeCorrect()) {
			if(this.isUnique()) {
				if (this.manager.getPlayer().isPresent()) {
					this.customModel.savePlayerPiece(this.manager.getPlayer().get());
				} else {
					if(this.manager.getTempCustom().isEmpty()) {
						this.manager.initRtCustomList();
					}
					this.customModel.saveRtPiece(this.manager.getRtCustom());
				}
				this.customModel.refresh();
				this.customView.savedPiece();
				this.customView.start();
			}else {
				this.customView.alreayOnCustomPieceList();
			}
		}else {
			this.customView.incorrectTypePiece();
		}
	}
	
	private boolean isUnique() { //TODO implement control on unique Piece
		return true;
	}
	
	private boolean isTypeCorrect() {

		Boolean correctType = true;
		if (this.getSquares().isEmpty() || this.getSquares().size() == 1) {
			correctType = false;
		} else {
			Set<Pair<Integer, Integer>> wrongs = new HashSet<>();
			this.getSquares().stream().forEach(p -> {
				if (!(this.getSquares().contains(new Pair<>(p.getX() - 1, p.getY()))
						|| this.getSquares().contains(new Pair<>(p.getX() + 1, p.getY()))
						|| this.getSquares().contains(new Pair<>(p.getX(), p.getY() - 1))
						|| this.getSquares().contains(new Pair<>(p.getX(), p.getY() + 1)))) {
					System.out.println("if of wrongs");
					wrongs.add(p);
				}
			});

			if (!wrongs.isEmpty()) {
				correctType = false;
			}
		}

		return correctType;
	}
	
//	@Override
//	public void saveAttempt() {
//		
//		Boolean correctType = true;
//		// TODO check if the type of piece is correct (NO DIAGONAL) or if it already on the custom piece list before save it
//		if (this.customModel.getHitSquares().isEmpty()){
////				|| this.customModel.getSquares().size() == 1) {
////			System.out.println("just one");
//			correctType = false;
//		}else {
//			Set<Pair<Integer, Integer>> wrongs = new HashSet<>();
//			this.customModel.getHitSquares().stream().forEach(p -> {
//				if (!(this.customModel.getHitSquares().contains(new Pair<>(p.getX() - 1, p.getY()))
//						|| this.customModel.getHitSquares().contains(new Pair<>(p.getX() + 1, p.getY()))
//						|| this.customModel.getHitSquares().contains(new Pair<>(p.getX(), p.getY() - 1))
//						|| this.customModel.getHitSquares().contains(new Pair<>(p.getX(), p.getY() + 1)))) {
//					System.out.println("if of wrongs");
//					wrongs.add(p);
//				}
//			});
//			if(!wrongs.isEmpty()) {
//				correctType = false;
//			}
//		}
//		if(!correctType) {
//			this.customView.incorrectTypePiece();
//		}else {
////			if (!this.customModel.isUnique()) {
////				this.customView.alreayOnCustomPieceList();
////			} else {
//				this.customModel.savePiece();
//				this.customModel.refresh();
//				this.customView.savedPiece();
//				this.customView.start();
////			}
//		}
//	
//	}

	@Override
	public void clearData() {
		this.customModel.refresh();
	}

	@Override
	public Set<Pair<Integer, Integer>> getSquares() {
		return this.customModel.getHitSquares();
	}


}
