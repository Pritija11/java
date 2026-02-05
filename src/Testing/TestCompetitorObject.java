package Testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import backend.Competitor;
import backend.Name;

/**
 * Unit tests for verifying the Competitor object integrity.
 * This class ensures that the Competitor constructor correctly assigns values 
 * and that all getter methods retrieve the expected data.
 * * @author Pritija Ghising
 * @version 1.0
 */

class TestCompetitorObject {
	
	/**
     * Verifies that a Competitor object is correctly initialized and 
     * that all instance variables (ID, Name, Level, Age, and Scores) 
     * are stored and retrieved accurately.
     */

	@Test
	public void testCompetitorCreation() {
	    int[] scores = {3, 4, 5, 2, 4};
	    Competitor c = new Competitor(101, new Name("Pritija", "Ghising"), "Beginner", 15, scores);

	    assertEquals(101, c.getCompetitorID());
	    assertEquals("Pritija", c.getName().getFirstName());
	    assertEquals("Ghising", c.getName().getLastName());
	    assertEquals("Beginner", c.getLevel());
	    assertEquals(15, c.getAge());
	    assertArrayEquals(scores, c.getScoreArray());
	}

}
