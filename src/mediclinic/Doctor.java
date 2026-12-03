/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediclinic;

/**
 *
 * @author Tarun
 */
public class Doctor {
     // Variables used to store the doctor's information
    private String doctorId;
    private String lastName;
    private String firstName;
    private String homeAddress;
    private String contactNumber;

    /**
     * Constructor used when creating a new Doctor object.
     */
    public Doctor(String doctorId, String lastName, String firstName,
            String homeAddress, String contactNumber) {

        this.doctorId = doctorId;
        this.lastName = lastName;
        this.firstName = firstName;
        this.homeAddress = homeAddress;
        this.contactNumber = contactNumber;
    }

    // Returns the doctor's ID
    public String getDoctorId() {
        return doctorId;
    }

    // Changes the doctor's ID
    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    // Returns the doctor's last name
    public String getLastName() {
        return lastName;
    }

    // Changes the doctor's last name
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Returns the doctor's first name
    public String getFirstName() {
        return firstName;
    }

    // Changes the doctor's first name
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Returns the doctor's home address
    public String getHomeAddress() {
        return homeAddress;
    }

    // Changes the doctor's home address
    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    // Returns the doctor's contact number
    public String getContactNumber() {
        return contactNumber;
    }

    // Changes the doctor's contact number
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
    
    
    
}
