package preview;

import java.awt.Color;
import java.util.Set;

import pair.Pair;

public interface Preview {

	Set<Pair<Integer, Integer>> newPreview();
	
	Color getColor();
}
