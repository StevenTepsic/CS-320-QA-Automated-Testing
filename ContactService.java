//This file contains the container to hold the contacts and change the elements


import java.util.HashMap;

public class ContactService {
	//we will use a hashmap for its quick average searches and insertions
	private HashMap<String, Contact> contacts = new HashMap<>();

	//function to add contacts
	public void addContact(Contact contact) {
		//validate ID is unique
		if (contacts.containsKey(contact.getId())) {
			throw new IllegalArgumentException("Contact exists");
		}
	
		//adds contact to hash
		contacts.put(contact.getId(), contact);
	}
	
	//function to delete contacts
	public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found");
        }
        contacts.remove(contactId);
    }
	
	//function to update contact first name
	public void updateFirstName(String Id, String firstName) {
        if (!contacts.containsKey(Id)) {
            throw new IllegalArgumentException("Contact not found");
        }
        contacts.get(Id).setFirstName(firstName);
    }
	
	//function to update contact last name
	public void updateLastName(String Id, String lastName) {
        if (!contacts.containsKey(Id)) {
            throw new IllegalArgumentException("Contact not found");
        }
        contacts.get(Id).setLastName(lastName);
    }
	
	//function to update contact phone number
	public void updatePhone(String Id, String phone) {
        if (!contacts.containsKey(Id)) {
            throw new IllegalArgumentException("Contact not found");
        }
        contacts.get(Id).setPhone(phone);
    }
	
	//function to update contact address
	public void updateAddress(String contactId, String address) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found");
        }
        contacts.get(contactId).setAddress(address);
    }
}