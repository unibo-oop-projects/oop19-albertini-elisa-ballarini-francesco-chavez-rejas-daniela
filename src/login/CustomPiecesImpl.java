package login;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CustomPiecesImpl implements CustomPieces {
	
	private List<Custom> pieces = new ArrayList<>();

	//FIXME you can do in a better way when a new CustomPieces has to be instanziated
	@JsonCreator
	public CustomPiecesImpl(@JsonProperty("pieces") List<Custom> pieces) {
		this.pieces.addAll(pieces); 
    }

	@Override
	public void setPieces(List<Custom> newList) {
		this.pieces = newList;
	}

	@Override
	public List<Custom> getPieces() {
		return this.pieces;
	}

	@Override
	public void addPiece(Custom newPiece) {
//TODO I don't need this control only if I instantiate the obj with elements in it 
//		if(this.pieces == null) {
//			this.pieces = new ArrayList<>();
//		}
		this.pieces.add(newPiece);
	}
	
	@Override
	public String toString() {
		return "CustomPieces: ["+this.pieces+"]";
	}
	
	
	

}
