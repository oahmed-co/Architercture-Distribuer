package ma.estn;

public class Etudiant {
	private String firstName;
	private String lastName;
	private float note;

	public Etudiant() {} 
	
	public void setFirstName(String FirstName) {
		this.firstName = FirstName;
	}
	
	public void setLastName(String LastName) {
		this.lastName = LastName;
	}
	
	
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}

	public double getNote() {
		return note;
	}

	public void setNote(float note) {
		this.note = note;
	}
	
	

}
