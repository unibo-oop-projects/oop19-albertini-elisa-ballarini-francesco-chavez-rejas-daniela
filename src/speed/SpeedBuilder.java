package speed;

/**
 * this interface models the builder for the object Speed
 * @author Elisa Albertini
 *
 */
public interface SpeedBuilder {

	/**
	 * Sets the pause, which is mandatory
	 */
	SpeedBuilder setPause(int pause);
	
	/**
	 * If everything is set, it build the object Speed 
	 */
	Speed build();
}
