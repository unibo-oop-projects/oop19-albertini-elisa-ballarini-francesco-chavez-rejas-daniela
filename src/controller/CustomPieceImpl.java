package controller;

import java.awt.Color;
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
	private ControllerManager controllerManager;
	
	public CustomPieceImpl(ControllerManager controllerManager) {
		super(controllerManager);
		this.controllerManager = controllerManager; 
		this.customModel = new CustomPieceModelImpl();
		this.createView();
	}

	@Override
	public void createView() {
		this.customView = new ViewCustomPieceImpl(this);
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
		// TODO check if the type of piece is correct (NO DIAGONAL) or if it already on the custom piece list before save it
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
