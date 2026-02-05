package Testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import backend.Competitor;
import backend.CompetitorList;
import backend.Name;

/**
 * Unit tests for the score frequency distribution in CompetitorList.
 * This class ensures that the system correctly counts the occurrence 
 * of each individual score (0-5) across multiple competitors and rounds.
 * * @author Pritija Ghising
 * @version 1.0
 */

class TestScoreFrequency {

	/**
     * Verifies that getScoreFrequency accurately tallies scores from 
     * different competitors. It checks that the resulting array correctly 
     * maps the index to the score value and the value to the frequency.
     */
	@Test
	public void testScoreFrequency() {
	    CompetitorList list = new CompetitorList();
	    list.addCompetitor(new Competitor(1, new Name("A","B"), "Beginner", 15, new int[]{0,1,2,3,4}));
	    list.addCompetitor(new Competitor(2, new Name("C","D"), "Beginner", 15, new int[]{1,1,2,2,2}));

	    int[] freq = list.getScoreFrequency();
	    assertEquals(1, freq[0]); 
	    assertEquals(3, freq[1]); 
	    assertEquals(4, freq[2]); 
	    assertEquals(1, freq[3]);
	    assertEquals(1, freq[4]);
	    assertEquals(0, freq[5]);
	}


}
