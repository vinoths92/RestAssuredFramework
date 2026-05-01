package pojo;

public class Address {
	private String city;
	private String street;
	private int number;
	private String zipcode;
	
	public Address(String city,String street, int number, String zipcode) {
		this.city=city;
		this.street=street;
		this.number=number;
		this.zipcode=zipcode;
	}
	public String getCity() {
		return city;
	}
	
	public void setCity() {
		this.city=city;
	}
	
	public String getStreet() {
		return street;
	}
	
	public void setStreet() {
		this.street=street;
	}
	public int getNumber() {
		return number;
	}
	
	public void setNumber() {
		this.number=number;
	}
	
	public String getZipcode() {
		return zipcode;
	}
	
	public void setZipcode() {
		this.zipcode=zipcode;
	}
	
	
}
