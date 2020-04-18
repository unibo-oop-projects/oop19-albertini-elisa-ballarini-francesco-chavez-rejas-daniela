package preview;

import java.awt.Color;
import java.util.Set;

import pair.Pair;

/**
 * This class implements the methods for the preview of the piece on the
 * playground
 * 
 * @author Elisa Albertini
 */
public interface Preview {

	/**
	 * this method
	 * 
	 * @return the coordinates of the preview of the piece on the playground
	 */
	Set<Pair<Integer, Integer>> newPreview();

	/**
	 * this method
	 * 
	 * @return the color of the piece (the color is the same color of the original
	 *         piece but trasparent)
	 */
	Color getColor();
}
