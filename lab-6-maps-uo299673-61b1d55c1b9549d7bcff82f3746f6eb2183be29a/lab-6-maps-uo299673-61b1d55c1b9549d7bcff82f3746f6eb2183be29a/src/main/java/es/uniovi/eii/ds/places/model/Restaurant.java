package es.uniovi.eii.ds.places.model;

public class Restaurant {
	
	private String name;
	private String address;
	private String phone;

	public Restaurant(String name, String address, String phone) {
		this.name = name;
		this.address = address;
		this.phone = phone;
	}
	

	public void setName(String name) {
		this.name = name;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String name() {
		return name;
	}

	public String address() {
		return address;
	}

	public String phone() {
		return phone;
	}

	// Call the restaurant
	public void call() {
		System.out.printf("Calling %s...%n", phone);
	}
}
