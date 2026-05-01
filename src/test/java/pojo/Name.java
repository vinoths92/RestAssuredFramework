package pojo;

public class Name {
	private String firstname;
	private String lastname;
	
	public Name(String firstname, String lastname) {
		this.firstname=firstname;
		this.lastname=lastname;
	}
	
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname() {
		this.firstname=firstname;
	}
	
	public String getLastname() {
		return lastname;
	}
	
	public void setLastname() {
		this.lastname=lastname;
	}
	
}
