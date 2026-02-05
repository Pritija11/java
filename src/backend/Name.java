package backend;

/**
 * Name class
 * Represents the name of a competitor.
 * This class stores the first and last name and provides methods to retrieve 
 * the full name and the competitor's initials.
 * * @author Pritija Ghising
 * @version 1.0
 */
public class Name {

	/** The competitor's first name. */
 private String firstName;
 /** The competitor's last name. */
 private String lastName;

 
 /**
  * Constructs a Name object with a first and last name.
  * * @param firstName The competitor's first name.
  * @param lastName The competitor's last name.
  */
 
 public Name(String firstName, String lastName) {
     this.firstName = firstName;
     this.lastName = lastName;
 }

 /**
  * Returns the first name.
  * @return The first name string.
  */
 
 public String getFirstName() {
     return firstName;
 }

 /**
  * Returns the last name.
  * @return The last name string.
  */
 
 public String getLastName() {
     return lastName;
 }

 
 /**
  * Returns the first and last name combined.
  * @return The full name .
  */
 
 public String getFullName() {
     return firstName + " " + lastName;
 }

 /**
  * Generates initials from the first and last names.
  * Handles potential null or empty strings to prevent errors.
  * * @return A string containing the first letter of each name (e.g., "JD").
  */
 
 public String getInitials() {
	 String f = (firstName != null && !firstName.isEmpty()) ? firstName.substring(0,1) : "";
	    String l = (lastName != null && !lastName.isEmpty()) ? lastName.substring(0,1) : "";
	    return f + l;
 }
}