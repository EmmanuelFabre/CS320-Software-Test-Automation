
// AUTHOR: Emmanuel Fabre
// Unit tests for ContactService class
// Tests check for uniqueness when creating new ID, deleting contacts, updating fields, and handling nonexistent contacts


package contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class ContactServiceTest {
	
	// Check that new contacts have to be unique
	@Test
	void testContactUniqueness() {
		ContactService service = new ContactService();
		Contact contact = new Contact("8008889999", "John", "Smith", "8008889999", "123 StreetName");
		service.addContact(contact);
		// create new contact above, create duplicate below, confirm exception
		Contact duplicate = new Contact("8008889999", "Jane", "Smith", "8008889999", "123 StreetName");
		// check exception using assertThrows()
		assertThrows(IllegalArgumentException.class, () -> {
		service.addContact(duplicate);
		});
		
	}
	
	// test that deleted contacts are deleted /  non longer accessible
	@Test
	void testDeleteContact() {
		ContactService service = new ContactService();
		Contact contact = new Contact("8008889999", "John", "Smith", "8008889999", "123 StreetName");
		service.addContact(contact);
		service.deleteContact("8008889999");
		// add and delete contact using contactID string, confirm exception
		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteContact("8008889999");
			});
	}
	
	
	// below is method to update a contact 
	
	@Test
	void testUpdateFirstName() {
		ContactService service = new ContactService();
		Contact contact = new Contact("8008889999", "John", "Smith", "8008889999", "123 StreetName");
		service.addContact(contact);
		service.updateFirstName("8008889999", "Jane");
		// add and delete contact using contactID string, confirm exception
		assertEquals("Jane", contact.getFirstName());
			
		}
		
		@Test 
		void testUpdateLastName() {
			ContactService service = new ContactService();
			Contact contact = new Contact("8008889999", "John", "Smith", "8008889999", "123 StreetName");
			service.addContact(contact);
			service.updateLastName("8008889999", "Swanson");
			// add and delete contact using contactID string, confirm exception
			assertEquals("Swanson", contact.getLastName());
			
		}
		
		@Test 
		void testUpdatePhone() {
			ContactService service = new ContactService();
			Contact contact = new Contact("8008889999", "John", "Smith", "8008889999", "123 StreetName");
			service.addContact(contact);
			service.updatePhone("8008889999", "8888888888");
			// add and delete contact using contactID string, confirm exception
			assertEquals("8888888888", contact.getPhone());
			
		}
		
		@Test 
		void testUpdateAddress() {
			ContactService service = new ContactService();
			Contact contact = new Contact("8008889999", "John", "Smith", "8008889999", "123 StreetName");
			service.addContact(contact);
			service.updateAddress("8008889999", "456 StreetName");
			// add and delete contact using contactID string, confirm exception
			assertEquals("456 StreetName", contact.getAddress());
			
		}
		
		// Tests for updating details about nonexistent account
		// test SHOULD return exceptions
		// Test for deleting a nonexistent account
		
		@Test
		void testUpdateFirstNameNonexistentAccount() {
			ContactService service = new ContactService();
			assertThrows(IllegalArgumentException.class, () -> {
				service.updateFirstName("1234567890", "John");
			});
			
		}
		
		@Test
		void testUpdateLastNameNonexistentAccount() {
			ContactService service = new ContactService();
			assertThrows(IllegalArgumentException.class, () -> {
				service.updateLastName("1234567890", "Swanson");
			});
			
		}
		
		@Test
		void testUpdatePhoneNonexistentAccount() {
			ContactService service = new ContactService();
			assertThrows(IllegalArgumentException.class, () -> {
				service.updatePhone("1234567890", "8008889999");
			});
			
		}
		@Test
		void testUpdateAddressNonexistentAccount() {
			ContactService service = new ContactService();
			assertThrows(IllegalArgumentException.class, () -> {
				service.updateAddress("1234567890", "123 StreetName");
			});
			
		}
		
		@Test
		void testDeleteNonexistentAccount() {
			ContactService service = new ContactService();
			assertThrows(IllegalArgumentException.class, () -> {
				service.deleteContact("1234567890");
			});
			
		}
		
		
	
	

		
	
}
	