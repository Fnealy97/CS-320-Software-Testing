import java.util.HashMap;
import java.util.Map;

public class ContactService {
//In memory storage
	private final Map<String, Contact> contacts = new HashMap<>();

//Adds contact with unique ID
	public void addContact(Contact contact) {
		if (contact == null) {
			throw new IllegalArgumentException("Contact cannot be null");
		}
		if (contacts.containsKey(contact.getContactId())) {
			throw new IllegalArgumentException("Contact ID already exists");
		}
		contacts.put(contact.getContactId(), contact);
	}

// deletes by ID
	public void deleteContact(String contactId) {
		if (!contacts.containsKey(contactId)) {
			throw new IllegalArgumentException("Contact ID does not exist");
		}
		contacts.remove(contactId);
	}

//Retrieve contact by ID
	public Contact getContact(String contactId) {
		if (!contacts.containsKey(contactId)) {
			throw new IllegalArgumentException("Contact ID does not exist");
		}
		return contacts.get(contactId);
	}

//Update first name
	public void updateFirstName(String contactId, String firstName) {
		getContact(contactId).setFirstName(firstName);
	}

//Update last Name
	public void updateLastName(String contactId, String lastName) {
		getContact(contactId).setLastName(lastName);
	}

//Update phone number
	public void updatePhone(String contactId, String phone) {
		getContact(contactId).setPhone(phone);
	}

//Update address
	public void updateAddress(String contactId, String address) {
		getContact(contactId).setAddress(address);
	}
}