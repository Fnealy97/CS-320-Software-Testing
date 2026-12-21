import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

	private ContactService service;
	private Contact contact;

	// Initialize new service and contact before tests
	@BeforeEach
	public void setUp() {
		service = new ContactService();

		contact = new Contact("1001", "John", "Smith", "1234567890", "123 Main Street");
	}

//Test adding a contact
	@Test
	public void testAddContact() {
		service.addContact(contact);

		assertEquals(contact, service.getContact("1001"));
	}

	// Test adding multiple contacts with unique IDs
	@Test
	public void testAddMultipleContacts() {
		Contact secondContact = new Contact("1002", "Jane", "Doe", "9876543210", "456 Oak Street");

		service.addContact(contact);
		service.addContact(secondContact);

		assertEquals(contact, service.getContact("1001"));
		assertEquals(secondContact, service.getContact("1002"));
	}

	// Test adding null contact
	@Test
	public void testAddNullContact() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.addContact(null);
		});
	}

	// Test adding duplicate contact IDs
	@Test
	public void testDuplicateContactId() {
		service.addContact(contact);

		Contact duplicateContact = new Contact("1001", "Jane", "Doe", "9876543210", "456 Oak Street");
		assertThrows(IllegalArgumentException.class, () -> {
			service.addContact(duplicateContact);
		});

		assertEquals(contact, service.getContact("1001"));
	}

	// Test deleting existing contact
	@Test
	public void testDeleteContact() {
		service.addContact(contact);
		service.deleteContact("1001");

		assertThrows(IllegalArgumentException.class, () -> {
			service.getContact("1001");
		});
	}

	// Test deleting nonexistent contact
	@Test
	public void testDeleteNonexistentContact() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteContact("9999");
		});
	}

	// Test retrieving nonexistent contact
	@Test
	public void testGetNonexistentContact() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.getContact("9999");
		});
	}

	// Test updating first name
	@Test
	public void testUpdateFirstName() {
		service.addContact(contact);

		service.updateFirstName("1001", "James");

		assertEquals("James", service.getContact("1001").getFirstName());
	}

	// Test updating last name
	@Test
	public void testUpdateLastName() {
		service.addContact(contact);

		service.updateLastName("1001", "Brown");

		assertEquals("Brown", service.getContact("1001").getLastName());
	}

	// Test updating phone number
	@Test
	public void testUpdatePhone() {
		service.addContact(contact);

		service.updatePhone("1001", "9876543210");

		assertEquals("9876543210", service.getContact("1001").getPhone());
	}

	// Test updating address
	@Test
	public void testUpdateAddress() {
		service.addContact(contact);

		service.updateAddress("1001", "456 Oak Street");

		assertEquals("456 Oak Street", service.getContact("1001").getAddress());
	}

	// Test updating nonexistent contact
	@Test
	public void testUpdateNonexistentContact() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.updateFirstName("9999", "James");
		});

		assertThrows(IllegalArgumentException.class, () -> {
			service.updateLastName("9999", "Brown");
		});

		assertThrows(IllegalArgumentException.class, () -> {
			service.updatePhone("9999", "9876543210");
		});

		assertThrows(IllegalArgumentException.class, () -> {
			service.updateAddress("9999", "456 Oak Street");
		});
	}

	// Test updating with an invalid first name
	@Test
	public void testInvalidFirstNameUpdate() {
		service.addContact(contact);

		assertThrows(IllegalArgumentException.class, () -> {
			service.updateFirstName("1001", "ABCDEFGHIJK");
		});

		assertEquals("John", service.getContact("1001").getFirstName());
	}

	// Test updating with an invalid last name
	@Test
	public void testInvalidLastNameUpdate() {
		service.addContact(contact);

		assertThrows(IllegalArgumentException.class, () -> {
			service.updateLastName("1001", "ABCDEFGHIJK");
		});

		assertEquals("Smith", service.getContact("1001").getLastName());
	}

	// Test updating with an invalid phone number
	@Test
	public void testInvalidPhoneUpdate() {
		service.addContact(contact);

		assertThrows(IllegalArgumentException.class, () -> {
			service.updatePhone("1001", "123456789");
		});

		assertEquals("1234567890", service.getContact("1001").getPhone());
	}

	// Test updating with an invalid address
	@Test
	public void testInvalidAddressUpdate() {
		service.addContact(contact);

		assertThrows(IllegalArgumentException.class, () -> {
			service.updateAddress("1001", "1234567890123456789012345678901");
		});

		assertEquals("123 Main Street", service.getContact("1001").getAddress());
	}
}
