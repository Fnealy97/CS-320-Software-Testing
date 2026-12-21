import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactTest {
//Test valid contact
	@Test
	public void testContactCreation() {
		Contact contact = new Contact("1001", "John", "Smith", "1234567890", "123 Main Street");
		assertEquals("1001", contact.getContactId());
		assertEquals("John", contact.getFirstName());
		assertEquals("Smith", contact.getLastName());
		assertEquals("1234567890", contact.getPhone());
		assertEquals("123 Main Street", contact.getAddress());
	}

//Test Contact ID requirements
	@Test
	public void testContactIdTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678901", "John", "Smith", "1234567890", "123 Main Street");
		});
	}

	@Test
	public void testContactIdNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "John", "Smith", "1234567890", "123 Main Street");
		});

	}

//Test first name requirements
	@Test
	public void testFirstNameTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1001", "ABCDEFGHIJK", "Smith", "1234567890", "123 Main Street");
		});
	}

	@Test
	public void testFirstNameNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1001", null, "Smith", "1234567890", "123 Main Street");
		});
	}

	// Test last name requirements
	@Test
	public void testLastNameTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1001", "John", "ABCDEFGHIJK", "1234567890", "123 Main Street");
		});
	}

	@Test
	public void testLastNameNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1001", "John", null, "1234567890", "123 Main Street");
		});
	}

	// Test phone number requirements
	@Test
	public void testPhoneTooShort() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1001", "John", "Smith", "123456789", "123 Main Street");
		});
	}

	@Test
	public void testPhoneTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1001", "John", "Smith", "12345678901", "123 Main Street");
		});
	}

	@Test
	public void testPhoneNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1001", "John", "Smith", null, "123 Main Street");
		});
	}

	@Test
	public void testPhoneContainsLetters() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1001", "John", "Smith", "123456789A", "123 Main Street");
		});
	}

//Test address requirements
	@Test
	public void testAddressTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1001", "John", "Smith", "1234567890", "1234567890123456789012345678901");
		});
	}

	@Test
	public void testAddressNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1001", "John", "Smith", "1234567890", null);
		});
	}

//Test maximum allowed field lengths
	@Test
	public void testMaximumFieldLengths() {
		assertDoesNotThrow(() -> {
			new Contact("1234567890", "ABCDEFGHIJ", "ABCDEFGHIJ", "1234567890", "123456789012345678901234567890");
		});
	}

//Test updating contact fields
	@Test
	public void testUpdateContactFields() {
		Contact contact = new Contact("1001", "John", "Smith", "1234567890", "123 Main Street");

		contact.setFirstName("James");
		contact.setLastName("Brown");
		contact.setPhone("9876543210");
		contact.setAddress("456 Oak Street");

		assertEquals("James", contact.getFirstName());
		assertEquals("Brown", contact.getLastName());
		assertEquals("9876543210", contact.getPhone());
		assertEquals("456 Oak Street", contact.getAddress());
		assertEquals("1001", contact.getContactId());
	}

	// Test invalid first name updates
	@Test
	public void testInvalidFirstNameUpdate() {
		Contact contact = new Contact("1001", "John", "Smith", "1234567890", "123 Main Street");

		assertThrows(IllegalArgumentException.class, () -> {
			contact.setFirstName(null);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			contact.setFirstName("ABCDEFGHIJK");
		});
		assertEquals("John", contact.getFirstName());
	}

	// Test invalid last name updates
	@Test
	public void testInvalidLastNameUpdate() {
		Contact contact = new Contact("1001", "John", "Smith", "1234567890", "123 Main Street");

		assertThrows(IllegalArgumentException.class, () -> {
			contact.setLastName(null);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			contact.setLastName("ABCDEFGHIJK");
		});
		assertEquals("Smith", contact.getLastName());
	}

	// Test invalid phone number updates
	@Test
	public void testInvalidPhoneUpdate() {
		Contact contact = new Contact("1001", "John", "Smith", "1234567890", "123 Main Street");

		assertThrows(IllegalArgumentException.class, () -> {
			contact.setPhone(null);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			contact.setPhone("123456789");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			contact.setPhone("12345678901");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			contact.setPhone("123456789A");
		});
		assertEquals("1234567890", contact.getPhone());
	}

	// Test invalid address updates
	@Test
	public void testInvalidAddressUpdate() {
		Contact contact = new Contact("1001", "John", "Smith", "1234567890", "123 Main Street");

		assertThrows(IllegalArgumentException.class, () -> {
			contact.setAddress(null);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			contact.setAddress("1234567890123456789012345678901");
		});
		assertEquals("123 Main Street", contact.getAddress());
	}
}