package Test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import Contact.Contact;
class ContactTest {
	@Test
	 void testValidContactCreation() {
		//Creates a valid Contact object that follows the specific parameters
        Contact contact = new Contact("1230976894", "Johnny", "Blaze", "7855476432", "810 Curry Ln, Apt D10");
        //Verify everything was initialized properly
        assertEquals("1230976894", contact.getContactID());
        assertEquals("Johnny", contact.getFirstName());
        assertEquals("Blaze", contact.getLastName());
        assertEquals("7855476432", contact.getPhone());
        assertEquals("810 Curry Ln, Apt D10", contact.getAddress());
    }
    @Test
    void testContactIdValidation() {
    	//Checks to see if null throws
        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "Lyle", "Pole", "1867840956", "555 Five Dr"));
       //Checks to see if the contact ID being longer than 10 characters throws
        assertThrows(IllegalArgumentException.class, () -> new Contact("11437869042", "Jacob", "Taylor", "1589043267", "321 Second St"));
    }
    @Test
    void testFirstNameValidation() {
    	//Tests to see if null first name throws
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", null, "Bill", "1574893104", "456 Usurper Ln"));
        //Tests to see if the name that is longer than 10 chars throws
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "12367890425", "Pazole", "9875431890", "905 Blister Ave"));
        //Creates a valid contact for testing
        Contact contact = new Contact("1", "Janessa", "Taylor", "0009998887", "458 Kirby Ln");
        //Updates first name 
        contact.setFirstName("Janessa");
        assertEquals("Janessa", contact.getFirstName());
        //Tests to make sure the null is rejected
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        //Tests to ensure the 11 char limit is rejected
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("21250983410"));
    }
    @Test
    void testLastNameValidation() {
    	//Null last name throws
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Jessie", null, "3124564531", "312 Second Blvd"));
        //11 char last name throws
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Jacob", "12345678901", "1234567890", "5555 Dork Rd"));
        //Valid contact
        Contact contact = new Contact("1", "Jill", "Dill", "7778889999", "306 Dill St");
        contact.setLastName("Smith");
        //Update last name
        assertEquals("Smith", contact.getLastName());
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null)); //Null should be rejected
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("12345678901")); //11 char should be rejected
    }
    @Test
    void testPhoneValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Jacob", "Taylor", null, "476 Cool Cr"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Jackson", "Brady", "430909101", "5148 Beans Dr")); // # is too short <10 characters
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Jess", "Blake", "12345987609", "361 Private St")); // # is too long >10 characters
        assertThrows(IllegalArgumentException.class, () ->new Contact("1", "John", "Doe", "719callnow", "607 Brady Blvd")); // Non numerical (letters)

        Contact contact = new Contact("1", "Kirby", "Odeen", "5556667777", "9090 Main Dr");
        contact.setPhone("0987654321");
        assertEquals("0987654321", contact.getPhone());
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123456789")); // Too short <10 characters
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345678901")); // Too long >10 characters
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("719-244-56")); // Non numerical (dashes)
    }
    @Test
    void testAddressValidation() {
        String maxAddress = "098765648738796132497612319112"; // 30 characters
        Contact contact = new Contact("1", "York", "Robert", "7685904365", maxAddress);
        assertEquals(maxAddress, contact.getAddress());
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Tom", "Brady", "6453829037", null));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Kyle", "Vinny", "1234567890", maxAddress + "1")); // 31 characters
        contact.setAddress("456 Elm St");
        assertEquals("456 Elm St", contact.getAddress());
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(maxAddress + "1"));
    }
}
