package projection;

import java.awt.*;
import java.util.*;
import pair.*;

/**
 * This class implements the methods for the preview of the piece on the
 * playground
 * 
 * @author Elisa Albertini
 */
public interface Projection {

	/**
	 * this method
	 * 
	 * @return the coordinates of the projection of the piece on the playground
	 */
	Set<Pair<Integer, Integer>> newProjection();

	/**
	 * this method
	 * 
	 * @return the color of the piece (the color is the same color of the original
	 *         piece but trasparent)
	 */
	Color getColor();
}
