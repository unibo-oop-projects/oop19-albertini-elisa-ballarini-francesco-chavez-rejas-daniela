package utilityTest;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import utility.Utils;

/**
 * @author danie
 * Test Utils class
 */
public class UtilsTest {
	
	
	/**
	 * Test separator
	 * Use "\\" to have just "\" to test. 
	 */
	@Test
	public void testSeparator() {
		String expectedSeparator = "\\";
		assertEquals(expectedSeparator, Utils.getFileSeparator());
	}
	
	/**
	 * Test media path
	 */
	@Test
	public void testMediaPath() {
		String expectedPath = ".\\..\\media\\";
		assertEquals(expectedPath, Utils.getMediaPath());
	}
}
