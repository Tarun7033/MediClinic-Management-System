/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediclinic;

/**
 *
 * @author Tarun
 */
public class Patient {
    
    // Variables used to store patient information
    private String nic;
    private String lastName;
    private String firstName;
    private String dateOfBirth;
    private String homeAddress;
    private String contactNumber;

    /**
     * Constructor used when creating a new Patient object.
     */
    public Patient(String nic, String lastName, String firstName,
            String dateOfBirth, String homeAddress,
            String contactNumber) {
        

        this.nic = nic;
        this.lastName = lastName;
        this.firstName = firstName;
        this.dateOfBirth = dateOfBirth;
        this.homeAddress = homeAddress;
        this.contactNumber = contactNumber;
    }

    // Returns the patient's NIC
    public String getNic() {
        
        return nic;
    }

    // Changes the patient's NIC
    public void setNic(String nic) {
        this.nic = nic;
    }

    // Returns the patient's last name
    public String getLastName() {
        return lastName;
    }

    // Changes the patient's last name
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Returns the patient's first name
    public String getFirstName() {
        return firstName;
    }

    // Changes the patient's first name
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Returns the patient's date of birth
    public String getDateOfBirth() {
        return dateOfBirth;
    }

    // Changes the patient's date of birth
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    // Returns the patient's home address
    public String getHomeAddress() {
        return homeAddress;
    }

    // Changes the patient's home address
    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    // Returns the patient's contact number
    public String getContactNumber() {
        return contactNumber;
    }

    // Changes the patient's contact number
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
    
    
    
    
    
}
