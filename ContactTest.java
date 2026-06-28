
// AUTHOR: Emmanuel Fabre
// Unit Tests for creating objects, validating getters, null checks, field formats/constraints.

package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class ContactTest {
	
	// create a valid contact
	// check if getters return correct value
	
	
	//  Tests on creating a contact, contact uniqueness, and deleting a contact
	@Test
	void testContactCreation() {
		Contact contact = new Contact("8008889999", "John", "Smith", "8008889999", "123 StreetName");
		assertEquals("8008889999", contact.getContactID());
		assertEquals("John", contact.getFirstName());
		assertEquals("Smith", contact.getLastName());
		assertEquals("8008889999", contact.getPhone());
		assertEquals("123 StreetName", contact.getAddress());
		// first test - contact - creates correctly and all getters return correct values.

		
	}
	

	
	
	
	// Tests to confirm [length, nulls, format] constraints 
	
	@Test 
	void testContactIDNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "John", "Smith", "8008889999", "123 StreetName");
		});
	}
	
	@Test 
	void testFirstNameNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("8008889999", null, "Smith", "8008889999", "123 StreetName");
		});
	}
	
	@Test 
	void testLastNameNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("8008889999", "John", null, "8008889999", "123 StreetName");
		});
	}
	
	@Test 
	void testPhoneNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("8008889999", "John", "Smith", null, "123 StreetName");
		});
	}
	
	@Test 
	void testAddressNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("8008889999", "John", "Smith", "8008889999", null);
		});
	}
	
	
	// field length tests below
	
	@Test
	void testContactIDTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("80088899991111", "John", "Smith", "8008889999", "123 StreetName");
		});
	}
	
	
	@Test
	void testFirstNameTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("8008889999", "JohnABCDEFGHIJK", "Smith", "8008889999", "123 StreetName");
		});
	}
	
	@Test
	void testLastNameTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("8008889999", "John", "SmithABCDEFGHIJK", "8008889999", "123 StreetName");
		});
	}
	
	@Test
	void testPhoneTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("8008889999", "John", "Smith", "8008889999123456789", "123 StreetName");
		});
	}
	
	@Test
	void testAddressTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("8008889999", "John", "Smith", "8008889999", "123 StreetNameABCDEFGHIJKLMNOPQRSTUVWXYZ");
		});
	}
	
	@Test
	void testPhoneTooShort() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("8008889999", "John", "Smith", "1", "123 StreetName");
		});
	}
	
	
	
	
	}
		
	
	
	




//