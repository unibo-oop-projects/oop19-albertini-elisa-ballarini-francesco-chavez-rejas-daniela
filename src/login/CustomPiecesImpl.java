package login;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CustomPiecesImpl implements CustomPieces {
	
//	@JsonProperty("pieces")
	private List<Custom> pieces;

//	public CustomPiecesImpl(Set<Custom> pieces) {
//		this.pieces = pieces;
//	}

//	public CustomPiecesImpl() {
//		this.pieces = new HashSet<>();
//	}

	@JsonCreator
	public CustomPiecesImpl(@JsonProperty("pieces") List<Custom> pieces) {
		this.pieces = pieces;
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
		if(this.pieces == null) {
			this.pieces = new ArrayList<>();
		}
		this.pieces.add(newPiece);
	}
	
	@Override
	public String toString() {
		return "CustomPieces: ["+this.pieces+"]";
	}
	
	
	

}
