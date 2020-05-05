package projection;

import java.awt.*;
import java.util.*;
import pair.*;

/**
 * This class has methods for the projection of the piece on the playground.
 */
public interface Projection {

	/**
	 * Alpha for projection color
	 */
	static final int transparency = 130;

	/**
	 * This method
	 * 
	 * @return the coordinates of the projection of the piece on the playground.
	 * In case the projection is enabled it returns an empty set. It is because the draw method doesn't 
	 * has a function to clean the projection so, when it is disabled, it will draw an empty set.
	 */
	Set<Pair<Integer, Integer>> newProjection();

	/**
	 * This method
	 * 
	 * @return the color of the projection (the color is the same of the original
	 *         piece but more transparent)
	 */
	Color getColor();
	
	/**
	 * This method set the sound reproduction enable or disable.
	 * @param isEnabled, it specified if the sound must be enabled or disabled.
	 */
	void setEnable(final boolean isEnabled);
	
	/**
	 * this method
	 * 
	 * @return true if sound is enabled, otherwise it returns false.
	 */
	boolean isEnabled();	
}
