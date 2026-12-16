package Test;
import org.junit.jupiter.api.Test;
import Contact.Contact;
import Contact.ContactService;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;

public class ContactServiceTest {
	 private ContactService service;
	    private Contact sampleContact;
	    @BeforeEach
	    void setUp() {
	        service = new ContactService();
	        sampleContact = new Contact("100", "Mandy", "Glock", "7198397654", "851 Daffodil St");
	    }
	    
	    @Test
	    void testAddContactSuccess() {
	    	//Create second contact
	        Contact secondContact = new Contact("200", "Alex", "Rivera", "5551234567", "102 Pine Ave");
	        service.addContact(sampleContact);
	        service.addContact(secondContact);
	        
	        Contact retrieved = service.getContact("100");
	        Contact retrievedSecond = service.getContact("200");
	        //Test to see if the contacts exist
	        assertNotNull(retrieved);
	        assertEquals("Mandy", retrieved.getFirstName());
	        assertNotNull(retrievedSecond);
	        assertEquals("Alex", retrievedSecond.getFirstName());
	    }

	    @Test
	    void testGetContactInvalidIdThrows() {
	        service.addContact(sampleContact);

	        assertThrows(IllegalArgumentException.class, () -> service.getContact("999")); // ID doesn't exist
	        assertThrows(IllegalArgumentException.class, () -> service.getContact(null)); // ID is null
	    }
	    
	    @Test
	    void testAddDuplicateOrNullContactThrows() {
	        service.addContact(sampleContact);
	        //Creating a 2nd contact under "Handy"
	        Contact duplicate = new Contact("100", "Handy", "Mandy", "9086734156", "420 Fire Ln");
	        
	        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
	        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
	    }
	    
	    @Test
	    void testDeleteContact() {
	        // Add two contacts and then delete the 2nd one
	        Contact secondContact = new Contact("200", "Alex", "Rivera", "5551234567", "102 Pine Ave");
	        service.addContact(sampleContact);
	        service.addContact(secondContact);

	        service.deleteContact("200");

	        assertThrows(IllegalArgumentException.class, () -> service.getContact("200")); // Confirm contact was removed
	        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("200")); // Deleting again throws
	        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null)); // Null ID throws
	    }
	    
	    @Test
	    void testUpdateContactFields() {
	    	//Update the contact ("100")
	        service.addContact(sampleContact);
	        service.updateFirstName("100", "Paul");
	        service.updateLastName("100", "Stepp");
	        service.updatePhone("100", "3338880087");
	        service.updateAddress("100", "765 Big Road St");
	        //Check to see if the updates stick
	        Contact updated = service.getContact("100");
	        assertEquals("Paul", updated.getFirstName());
	        assertEquals("Stepp", updated.getLastName());
	        assertEquals("3338880087", updated.getPhone());
	        assertEquals("765 Big Road St", updated.getAddress());
	    }
	    
	    @Test
	    void testUpdateNonExistentContactThrows() {
	    	//Trying to update with a nonexistent ID 
	        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("999", "Hannah"));
	        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("999", "Doty"));
	        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("999", "9098765423"));
	        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("999", "123 Fake St"));
	        //Trying to update with Null
	        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName(null, "Hannah"));
	        assertThrows(IllegalArgumentException.class, () -> service.updateLastName(null, "Doty"));
	        assertThrows(IllegalArgumentException.class, () -> service.updatePhone(null, "9098765423"));
	        assertThrows(IllegalArgumentException.class, () -> service.updateAddress(null, "123 Fake St"));
	    }
	    
	    @Test
	    void testUpdateWithInvalidFieldValuesThrows() {
	        service.addContact(sampleContact);
	        //Update with null and a first name that is too long
	        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("100", null));
	        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("100", "ThisNameIsTooLong"));
	        //Update with null and a last name that is too long
	        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("100", null));
	        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("100", "Thisisareallylongname"));
	        // Update phone # with null, >10, <10 chars, and different characters 
	        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("100", null)); //Null
	        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("100", "29657")); //Too Short
	        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("100", "12345678901")); //Too Long Phone #
	        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("100", "719callnow")); //Update w/ chars
	        //Update address with null and >30 chars
	        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("100", null)); //Null
	        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("100", "Address is longer than 30 characters")); //Long address
	    }
	}
