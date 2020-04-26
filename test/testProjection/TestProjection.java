package testProjection;

import static org.junit.Assert.assertEquals;

import java.awt.*;
import controllerManager.*;
import playController.*;
import projection.Projection;

/**
 * This class tests methods of class Projection, but I can't test the proper
 * coordinates returned by method Projection.newProjection() because they
 * depends from the board so it's impossible to have expected coordinates.
 * 
 * @author Elisa Albertini
 *
 */
public class TestProjection {
	private final ControllerManager controller = new ControllerManagerImpl();
	private final PlayController play = new PlayControllerImpl(this.controller);

	@org.junit.Test
	public void testColor() {
		final Color newColor = this.play.getProjection().getColor();
		assertEquals(newColor.getAlpha(), Projection.transparency);// same alpha
		assertEquals(newColor.getRed(), this.play.getGame().getCurrent().getColor().getRed());// same red
		assertEquals(newColor.getGreen(), this.play.getGame().getCurrent().getColor().getGreen());// same green
		assertEquals(newColor.getBlue(), this.play.getGame().getCurrent().getColor().getBlue());// same blue
	}
}
