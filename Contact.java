/*This file contains the contact Class for the ContactService Application
Steven Tepsic 3/19/2026*/

//contact class
class Contact {
	private final String id;  //final so it can not be updated
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
		
	//constructor
	public Contact(String id, String firstName, String lastName, String phone, String address) {
		
		//validate length and not null for Id
		if (id == null || id.length() > 10) {
			throw new IllegalArgumentException("Invalid Id");
		}
		
		//validate length and not null for firstName
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid first name");
		}
		
		//validate length and not null for lastName
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid last name");
		}
		
		//validate length and not null for phone number
		if (phone == null || phone.length() != 10 || !phone.matches("\\d+")) {
			throw new IllegalArgumentException("Invalid phone number");
		}
		
		//validate length and not null for address
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid address");
		}
		
		//sets the variables
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
	}
	
	//getter for Id
	public String getId() {
		return id;
	}
	
	//getter for firstName
	public String getFirstName() {
		return firstName;
	}
	
	//setter for firstName
	public void setFirstName(String name) {
		
		//validate length and not null for firstName
		if (name == null || name.length() > 10) {
			throw new IllegalArgumentException("Invalid first name");
		}
				
		this.firstName = name;
	}
	
	//getter for lastName
	public String getLastName() {
		return lastName;
	}
		
	//setter for lastName
	public void setLastName(String name) {
		
		//validate length and not null for lastName
		if (name == null || name.length() > 10) {
			throw new IllegalArgumentException("Invalid last name");
		}
		
		this.lastName = name;
	}
	
	//getter for phone number
	public String getPhone() {
		return phone;
	}
		
	//setter for phone number
	public void setPhone(String phone) {
		
		//validate length and not null for phone number
		if (phone == null || phone.length() != 10 || !phone.matches("\\d+")) {
			throw new IllegalArgumentException("Invalid phone number");
		}
		
		this.phone = phone;
	}
	
	//getter for address
	public String getAddress() {
		return address;
	}
		
	//setter for address
	public void setAddress(String address) {
		
		//validate length and not null for address
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid address");
		}
		
		this.address = address;
	}
}




