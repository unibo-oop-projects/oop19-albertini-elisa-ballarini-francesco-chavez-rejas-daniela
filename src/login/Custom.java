package login;

import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import pair.Pair;

@JsonDeserialize(as = CustomImpl.class)
public interface Custom {
	
	int getColor();
	
	void setColor(int newColor);
	
	List<Pair<Integer,Integer>> getCoords();
	
	Pair<Integer,Integer> getCenter();

	void setCoords(List<Pair<Integer, Integer>> coords);

	void setCenter(Pair<Integer, Integer> center);
}
