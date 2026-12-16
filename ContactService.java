package Contact;

import java.util.ArrayList;
import java.util.List;

public class ContactService {
	//Used to store contacts
    private final List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
    	//Reject null contacts
        if (contact == null || getContactOrNull(contact.getContactID()) != null) {
            throw new IllegalArgumentException("Duplicate or invalid entry");
        }
        contacts.add(contact);
    }
    //Method to delete contact
    public void deleteContact(String contactId) {
        contacts.remove(findContactById(contactId));
    }
    //Method used to update contact information
    public void updateFirstName(String id, String val) { findContactById(id).setFirstName(val); }
    public void updateLastName(String id, String val) { findContactById(id).setLastName(val); }
    public void updatePhone(String id, String val) { findContactById(id).setPhone(val); }
    public void updateAddress(String id, String val) { findContactById(id).setAddress(val); }

    public Contact getContact(String contactId) {
        return findContactById(contactId);
    }

    private Contact findContactById(String contactId) {
    	//Search for contact but throw exception if the search cant find anything
        Contact c = getContactOrNull(contactId);
        if (c == null) throw new IllegalArgumentException("No contact ID found");
        return c;
    }

    private Contact getContactOrNull(String contactId) {
    	//Return null if search ID is null
        if (contactId == null) return null;
        return contacts.stream().filter(c -> c.getContactID().equals(contactId)).findFirst().orElse(null);
    }
}
