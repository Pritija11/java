package Testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import backend.Competitor;
import backend.Name;

/**
 * Unit tests for the scoring algorithm of the Competitor class.
 * This class validates that the overall score is correctly weighted 
 * based on the difficulty level (Beginner, Intermediate, Advanced) 
 * assigned to the competitor.
 * * @author Your Name
 * @version 1.0
 */

class TestOverallScore {
	
	/**
     * Verifies that the getOverallScore method applies the correct 
     * mathematical weights to the average score.
     * Weights tested: Beginner (0.5), Intermediate (0.7), and Advanced (0.9).
     */

	@Test
	public void testOverallScoreCalculation() {
	    int[] scores = {4, 4, 4, 4, 4};
	    Competitor cBeginner = new Competitor(1, new Name("Ram", "Rai"), "Beginner", 16, scores);
	    Competitor cIntermediate = new Competitor(2, new Name("Pritija", "Ghising"), "Intermediate", 17, scores);
	    Competitor cAdvanced = new Competitor(3, new Name("Nirisha", "Yadav"), "Advanced", 18, scores);

	    assertEquals(4*0.5, cBeginner.getOverallScore(), 0.01);
	    assertEquals(4*0.7, cIntermediate.getOverallScore(), 0.01);
	    assertEquals(4*0.9, cAdvanced.getOverallScore(), 0.01);
	}

}
