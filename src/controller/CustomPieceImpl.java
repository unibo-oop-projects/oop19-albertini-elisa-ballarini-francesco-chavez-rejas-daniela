package controller;

import java.awt.Color;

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
		this.customView = new ViewCustomPieceImpl();
	}

	@Override
	public void setCurrentColor(Color newColor) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void hit(Pair<Integer, Integer> hitSquare) {
		// TODO Auto-generated method stub
		
	}


}
