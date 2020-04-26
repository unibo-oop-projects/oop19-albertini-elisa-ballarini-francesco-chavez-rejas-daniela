package projection;

import java.awt.*;
import java.util.*;
import pair.*;

/**
 * This class has methods for the projection of the piece on the playground.
 * 
 * @author Elisa Albertini
 */
public interface Projection {

	/**
	 * Alpha for projection color
	 */
	static final int transparency = 150;
	
	/**
	 * This method
	 * 
	 * @return the coordinates of the projection of the piece on the playground.
	 */
	Set<Pair<Integer, Integer>> newProjection();

	/**
	 * This method
	 * 
	 * @return the color of the projection (the color is the same of the original
	 *         piece but more transparent)
	 */
	Color getColor();
}
