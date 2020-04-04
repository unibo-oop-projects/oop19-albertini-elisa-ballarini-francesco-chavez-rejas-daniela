package controller;

import java.awt.Color;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import controllerManager.ControllerManager;
import view.ViewCustomPiece;
import view.ViewCustomPieceImpl;
import model.CostumPieceModel;
import model.CustomPieceModelImpl;
import pair.Pair;
import utility.Utils;

public class CustomPieceImpl extends AbstractController implements ControllerCustomPiece {

	private ViewCustomPiece customView;
	private CostumPieceModel customModel;
//	private ControllerManager controllerManager;
	
	public CustomPieceImpl(ControllerManager controllerManager) {
		super(controllerManager);
//		this.controllerManager = controllerManager; 
		this.customModel = new CustomPieceModelImpl();
		this.createView();
	}

	@Override
	public void createView() {
		this.customView = new ViewCustomPieceImpl(this);
		updateViewManager(this.customView);
	}

	@Override
	public void setCurrentColor(Color newColor) {
		if(!this.customModel.getCurrentColor().equals(newColor)) {
			this.customModel.setColor(newColor);
		}
	}

	@Override
	public void hit(Pair<Integer, Integer> hitSquare) {
		if(this.customModel.getSquares().contains(hitSquare)) {
			this.customModel.delete(hitSquare);
		}else {
			this.customModel.add(hitSquare);
		}
	}

	@Override
	public void saveAttempt() {
		
		Boolean correctType = true;
		// TODO check if the type of piece is correct (NO DIAGONAL) or if it already on the custom piece list before save it
		if (this.customModel.getSquares().isEmpty()
				|| this.customModel.getSquares().isEmpty()) {
			correctType = false;
		}else {
			Set<Pair<Integer, Integer>> wrongs = new HashSet<>();
			this.customModel.getSquares().stream().forEach(p -> {
				if (!(this.customModel.getSquares().contains(new Pair<>(p.getX() - 1, p.getY()))
						|| this.customModel.getSquares().contains(new Pair<>(p.getX() + 1, p.getY()))
						|| this.customModel.getSquares().contains(new Pair<>(p.getX(), p.getY() - 1))
						|| this.customModel.getSquares().contains(new Pair<>(p.getX(), p.getY() + 1)))) {
					wrongs.add(p);
				}
			});
			if(!wrongs.isEmpty()) {
				correctType = false;
			}
		}
		if(!correctType) {
			this.customView.incorrectTypePiece();
		}else {
			try {
				if(!(Utils.getCustomPieceList().isEmpty())) {
					if(Utils.getCustomPieceList().contains(this.customModel.getBlockCostumPiece())) {
						this.customView.alreayOnCustomPieceList();
					}
				}else {
					this.customModel.savePiece();
					this.customModel.refresh();
					this.customView.savedPiece();
					this.customView.start();
				}
			} catch (ClassNotFoundException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	
	}

	@Override
	public void clearData() {
		this.customModel.refresh();
	}

	@Override
	public Set<Pair<Integer, Integer>> getSquares() {
		return this.customModel.getSquares();
	}


}
