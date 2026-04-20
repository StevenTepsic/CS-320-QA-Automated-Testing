//This file is to test the requirements of the ContactService file
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


@DisplayName("Contact service test case")
class ContactServiceTest {
	
	//test contacts can be added to hash
	@Test
    void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
        service.addContact(contact);
    }
	
	//test to make sure Id is unique
	@Test
    void testAddDuplicateContact() {
        ContactService service = new ContactService();
        Contact contact1 = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
        Contact contact2 = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }
	
	// test that contacts can be deleted
    @Test
    void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
        service.addContact(contact);
        service.deleteContact("123456789");
    }


    // test to update first name
    @Test
    void testUpdateFirstName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
        service.addContact(contact);
        service.updateFirstName("123456789", "Jack");
        assertEquals("Jack", contact.getFirstName());
    }


    // Test update last name
    @Test
    void testUpdateLastName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
        service.addContact(contact);
        service.updateLastName("123456789", "Danger");
        assertEquals("Danger", contact.getLastName());
    }


    // Test update phone
    @Test
    void testUpdatePhone() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
        service.addContact(contact);
        service.updatePhone("123456789", "0987654321");
        assertEquals("0987654321", contact.getPhone());
    }

 
    // Test update address
    @Test
    void testUpdateAddress() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
        service.addContact(contact);
        service.updateAddress("123456789", "2830 W Liberty Ave #2");
        assertEquals("2830 W Liberty Ave #2", contact.getAddress());
    }

}
