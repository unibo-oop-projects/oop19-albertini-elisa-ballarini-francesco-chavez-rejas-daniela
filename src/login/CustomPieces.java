package login;

import java.util.List;
import java.util.Set;

public interface CustomPieces {
	
	void setPieces(List<Custom> newList);
	
	List<Custom> getPieces();
	
	void addPiece(Custom newPiece);
}
