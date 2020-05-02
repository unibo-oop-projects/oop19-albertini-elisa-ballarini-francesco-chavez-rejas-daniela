package login;

import java.util.List;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(as = CustomPiecesImpl.class)
public interface CustomPieces {
	
	void setPieces(List<Custom> newList);
	
	List<Custom> getPieces();
	
	void addPiece(Custom newPiece);
}
