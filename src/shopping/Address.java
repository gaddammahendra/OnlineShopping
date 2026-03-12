package shopping;

import java.io.Serializable;

public class Address implements Serializable {

	private String name;
	private String phone;
	private String street;
	private String city;
	private String state;
	private String pincode;
	
	public Address(String name, String phone, String street, String city, String state, String pincode) {
		this.name = name;
		this.phone = phone;
		this.street = street;
		this.city = city;
		this.state = state;
		this.pincode = pincode;
	}
	
	public String toString() {
		return name  + ", " + phone + ", " + street + ", " + city + ", " + state + ", " + pincode;
	}
	
}
