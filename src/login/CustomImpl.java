package login;

import java.awt.Color;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import pair.Pair;

public class CustomImpl implements Custom {
	
	private int color;
	private List<Pair<Integer, Integer>> coords;
	private Pair<Integer, Integer> center;

	public CustomImpl(final Color newColor, final List<Pair<Integer, Integer>> newCoords,
			final Pair<Integer, Integer> newCenter) {
		this.color = newColor.getRGB();
		this.coords = newCoords;
		this.center = newCenter;
	}
	
//	public CustomImpl() {
//		super();
//	}
	
	@JsonCreator
    public CustomImpl(
            @JsonProperty("color") int color,
            @JsonProperty("coords")List<Pair<Integer,Integer>> coords,
            @JsonProperty("center") Pair<Integer,Integer> center) {
        this.color = color;
        this.coords = coords;
        this.center = center;
    }

	@Override
	public int getColor() {
		return this.color;
	}
	
	@Override
	public void setColor(int color) {
		this.color = color;
	}

	@Override
	public void setCoords(List<Pair<Integer, Integer>> coords) {
		this.coords = coords;
	}
	
	@Override
	public void setCenter(Pair<Integer, Integer> center) {
		this.center = center;
	}

	@Override
	public List<Pair<Integer, Integer>> getCoords() {
		return this.coords;
	}

	@Override
	public Pair<Integer, Integer> getCenter() {
		return this.center;
	}
	
	@Override
	public String toString() {
		return "Custom [color = "+this.color+", coords= "+ this.coords + ", center = "+this.center+"]";
	}
}
