package Testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import backend.Name;

/**
 * Unit tests for the Name class.
 * This class verifies that name data is stored correctly and that 
 * the formatting methods for full names and initials produce the 
 * expected string outputs.
 * * @author Pritija Ghising
 * @version 1.0
 */

class TestName {
	
	/**
     * Verifies the creation of a Name object and tests all string 
     * manipulation methods including getFullName and getInitials.
     * It ensures that the first and last name components are correctly 
     * retrieved and formatted.
     */

	@Test
	public void testNameObjectCreation() {
	    Name name = new Name("Pritija", "Ghising");

	    assertEquals("Pritija", name.getFirstName());
	    assertEquals("Ghising", name.getLastName());
	    assertEquals("Pritija Ghising", name.getFullName());
	    assertEquals("PG", name.getInitials());
	}

}
