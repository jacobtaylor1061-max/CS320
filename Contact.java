package Contact;

public class Contact {
	//Store the contact details
	private String contactID;
	private String firstName;
	private String lastName;
	private String phone;
	private String Address;

	public Contact(String contactID, String firstName, String lastName, String phone, String address) {
		//Makes sure ID is not null nor does it exceed the 10 char limit
		 if (contactID == null || contactID.length() > 10) {
	            throw new IllegalArgumentException("Contact ID is invalid. ID must be <= 10 characters long and non-null");
	        }
		 this.contactID = contactID;
		 //Validate and assign remaining fields
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }
	//Getters for contact 
    public String getContactID() { return contactID; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getAddress() { return Address; }
    public void setFirstName(String firstName) {
    	//No null first name or longer than 10 chars
        if (firstName == null || firstName.length() > 10) throw new IllegalArgumentException("This first name is invalid");
        this.firstName = firstName;
    }    public void setLastName(String lastName) {
    	//No null last name or longer than 10 chars
        if (lastName == null || lastName.length() > 10) throw new IllegalArgumentException("This last name is invalid");
        this.lastName = lastName;
    }
    public void setPhone(String phone) {
    	//No null and is exactly 10 chars
        if (phone == null || !phone.matches("\\d{10}")) throw new IllegalArgumentException("This phone number is invalid");
        this.phone = phone;
    }
    public void setAddress(String address) {
    	//No null and is at most 30 chars
        if (address == null || address.length() > 30) throw new IllegalArgumentException("This address is invalid");
        this.Address = address;
    }
}