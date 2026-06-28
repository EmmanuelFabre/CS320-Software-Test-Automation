// AUTHOR: Emmanuel Fabre


// ContactService manages the contacts
//ContactService can add, delete, and update contacts
// Uses HashMap to store contacts using contactID as the key

package contact;

import java.util.HashMap;
import java.util.Map;



// if we use ArrayList we have to loop through the list to find a contact each time. 
// Use HashMap: its faster, and manages uniqueness better. 
// In HashMap, each key can only exist once (unique). 
// https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/HashMap.html


public class ContactService {
	private Map<String, Contact> contacts = new HashMap<>();
	
	
	public void addContact(Contact contact) {
		if (contacts.containsKey(contact.getContactID())) {
			throw new IllegalArgumentException("Contact ID already exists");
			
		}
		contacts.put(contact.getContactID(), contact);
	}
	// Above checks that ID is not already taken. If not, it adds the contact
	
	public void deleteContact(String contactID) {
		if (!contacts.containsKey(contactID)) {
			throw new IllegalArgumentException("Contact not found");
		}
		contacts.remove(contactID);
	}
	// Above checks that contact exists. If so, it deletes contact
	
	
	// below is update methods to update a contact if contact exists.
	
	public void updateFirstName(String contactID, String firstName) {
		if (!contacts.containsKey(contactID)) {
			throw new IllegalArgumentException("Contact not found");
		}
		contacts.get(contactID).setFirstName(firstName);
	}
	
	public void updateLastName(String contactID, String lastName) {
		if (!contacts.containsKey(contactID)) {
			throw new IllegalArgumentException("Contact not found");
		}
		contacts.get(contactID).setLastName(lastName);
	}
	
	public void updatePhone(String contactID, String phone) {
		if (!contacts.containsKey(contactID)) {
			throw new IllegalArgumentException("Contact not found");
		}
		contacts.get(contactID).setPhone(phone);
	}
	
	public void updateAddress(String contactID, String address) {
		if (!contacts.containsKey(contactID)) {
			throw new IllegalArgumentException("Contact not found");
		}
		contacts.get(contactID).setAddress(address);
	}
	
	
}