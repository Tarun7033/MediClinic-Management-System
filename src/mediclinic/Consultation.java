/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediclinic;

/**
 *
 * @author Tarun
 */
public class Consultation {
    
     // Variables used to store consultation information
    private String consultationId;
    private String consultationDate;
    private String doctorId;
    private String patientNic;
    private String remarks;

    /**
     * Constructor used when creating a new Consultation object.
     */
    public Consultation(String consultationId, String consultationDate,
            String doctorId, String patientNic, String remarks) {

        this.consultationId = consultationId;
        this.consultationDate = consultationDate;
        this.doctorId = doctorId;
        this.patientNic = patientNic;
        this.remarks = remarks;
    }

    // Returns the consultation ID
    public String getConsultationId() {
        return consultationId;
    }

    // Changes the consultation ID
    public void setConsultationId(String consultationId) {
        this.consultationId = consultationId;
    }

    // Returns the consultation date
    public String getConsultationDate() {
        return consultationDate;
    }

    // Changes the consultation date
    public void setConsultationDate(String consultationDate) {
        this.consultationDate = consultationDate;
    }

    // Returns the doctor's ID
    public String getDoctorId() {
        return doctorId;
    }

    // Changes the doctor's ID
    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    // Returns the patient's NIC
    public String getPatientNic() {
        return patientNic;
    }

    // Changes the patient's NIC
    public void setPatientNic(String patientNic) {
        this.patientNic = patientNic;
    }

    // Returns the consultation remarks
    public String getRemarks() {
        return remarks;
    }

    // Changes the consultation remarks
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    
}
