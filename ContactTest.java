//This file is to test the requirements of the Contact file
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


@DisplayName("Contact test case")
class ContactTest {
	// test contact can be created
    @Test
    void testValidContact() {
        Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
        assertNotNull(contact);
    }
	
	//test Id string length
    @Test
    void testIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Steven", "Tepsic", "1234567890", "123 Main St");
        });
    }
	
	//test Id not null
	@Test
	void testIdNotNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Steven", "Tepsic", "1234567890", "123 Main St");
        });
    }
	
	//test firstName string length
	 @Test
	 void testFirstNameTooLong() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("123456789", "Stevennnnnnnnnnnnnnn", "Tepsic", "1234567890", "123 Main St");
	        });
	    }
		
	//test firstName not null
	@Test
    void testFirstNameNotNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123456789", null, "Tepsic", "1234567890", "123 Main St");
        });
    }
	
	//test lastName string length
	@Test
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123456789", "Steven", "Tepsiccccccccccccccccc", "1234567890", "123 Main St");
        });
    }
	
	//test lastName not null
	@Test
    void testLastNameNotNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123456789", "Steven", null, "1234567890", "123 Main St");
        });
    }
	// test phone is digits only
	@Test
	void testPhoneNotDigits() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new Contact("123456789", "Steven", "Tepsic", "123abc456!", "123 Main St");
	    });
	}
	
	//test phone length
	@Test
    void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123456789", "Steven", "Tepsic", "123", "123 Main St");
        });
    }
	@Test
	void testPhoneTooLong() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new Contact("123456789", "Steven", "Tepsic", "12345678901", "123 Main St");
	    });
	}
	
	//test phone not null
	 @Test
	 void testPhoneNotNull() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("123456789", "Steven", "Tepsic", null, "123 Main St");
	        });
	    }
	
	//test address length
	 @Test
	void testAddressTooLong() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("123456789", "Steven", "Tepsic", "1234567890", "1234 Loooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooong St");
	        });
	    }
	
	//test address not null
	 @Test
	 void testAddressNotNull() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("123456789", "Steven", "Tepsic", "1234567890", null);
	        });
	    }
	 
	// firstName setter tests
	 @Test
	 void testSetFirstNameTooLong() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     assertThrows(IllegalArgumentException.class, () -> {
	         contact.setFirstName("Stevennnnnnnnnnnnnnn");
	     });
	 }

	 @Test
	 void testSetFirstNameNull() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     assertThrows(IllegalArgumentException.class, () -> {
	         contact.setFirstName(null);
	     });
	 }

	 @Test
	 void testSetFirstNameValid() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     contact.setFirstName("John");
	     assertEquals("John", contact.getFirstName());
	 }

	 // lastName setter tests
	 @Test
	 void testSetLastNameTooLong() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     assertThrows(IllegalArgumentException.class, () -> {
	         contact.setLastName("Tepsiccccccccccccccccc");
	     });
	 }

	 @Test
	 void testSetLastNameNull() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     assertThrows(IllegalArgumentException.class, () -> {
	         contact.setLastName(null);
	     });
	 }

	 @Test
	 void testSetLastNameValid() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     contact.setLastName("Smith");
	     assertEquals("Smith", contact.getLastName());
	 }

	 // phone setter tests
	 @Test
	 void testSetPhoneTooShort() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     assertThrows(IllegalArgumentException.class, () -> {
	         contact.setPhone("123");
	     });
	 }

	 @Test
	 void testSetPhoneTooLong() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     assertThrows(IllegalArgumentException.class, () -> {
	         contact.setPhone("12345678901");
	     });
	 }

	 @Test
	 void testSetPhoneNotDigits() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     assertThrows(IllegalArgumentException.class, () -> {
	         contact.setPhone("123abc456!");
	     });
	 }

	 @Test
	 void testSetPhoneNull() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     assertThrows(IllegalArgumentException.class, () -> {
	         contact.setPhone(null);
	     });
	 }

	 @Test
	 void testSetPhoneValid() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     contact.setPhone("0987654321");
	     assertEquals("0987654321", contact.getPhone());
	 }

	 // address setter tests
	 @Test
	 void testSetAddressTooLong() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     assertThrows(IllegalArgumentException.class, () -> {
	         contact.setAddress("1234 Loooooooooooooooooooooooooooooooong St");
	     });
	 }

	 @Test
	 void testSetAddressNull() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     assertThrows(IllegalArgumentException.class, () -> {
	         contact.setAddress(null);
	     });
	 }

	 @Test
	 void testSetAddressValid() {
	     Contact contact = new Contact("123456789", "Steven", "Tepsic", "1234567890", "123 Main St");
	     contact.setAddress("2830 W Liberty Ave #2");
	     assertEquals("2830 W Liberty Ave #2", contact.getAddress());
	 }
}