package Testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for the statistical logic within CompetitorList.
 * This class specifically verifies that the system can accurately identify 
 * the competitor with the highest overall weighted score from a collection.
 * * @author Pritija Ghising
 * @version 1.0
 */

import backend.Competitor;
import backend.CompetitorList;
import backend.Name;

class TestHighestScorer {
	
	/**
     * Verifies the getTopPerformer method logic.
     * Creates a controlled list of competitors with known scores and 
     * asserts that the competitor with the maximum calculated overall 
     * score is returned.
     */

	@Test
	public void testTopPerformer() {
	    CompetitorList list = new CompetitorList();
	    list.addCompetitor(new Competitor(1, new Name("Pritija","Ghising"), "Beginner", 15, new int[]{1,1,1,1,1}));
	    list.addCompetitor(new Competitor(2, new Name("Sandhya","Chaudhary"), "Beginner", 15, new int[]{5,5,5,5,5}));

	    Competitor top = list.getTopPerformer();
	    assertEquals(2, top.getCompetitorID());
	}


}
