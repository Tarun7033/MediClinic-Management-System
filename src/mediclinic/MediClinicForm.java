/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package mediclinic;
import java.util.LinkedList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Tarun
 */
public class MediClinicForm extends javax.swing.JFrame {
    
    // Linked list used to store all patient objects
     private LinkedList<Patient> patientList
            = new LinkedList<Patient>();

    // Linked list used to store all doctor objects
    private LinkedList<Doctor> doctorList
            = new LinkedList<Doctor>();

    // Linked list used to store all consultation objects
    private LinkedList<Consultation> consultationList
            = new LinkedList<Consultation>();

    // Stores the original NIC of the patient selected from the table
    private String selectedPatientNic = "";
    
    // Stores the original ID of the doctor selected from the table
    private String selectedDoctorId = "";

    /**
     * Creates new form MediClinicForm
     */
    public MediClinicForm() {
        initComponents();
        
          // Loads registered patients and doctors into the combo boxes
    refreshConsultationLists();

    // Displays the first automatic consultation ID
    updateNextConsultationId();
    }
    
        /**
     * Searches for a patient using the patient's NIC.
     * This method uses the linear search algorithm.
     */
    private Patient searchPatientByNic(String nic) {

        // Check each patient object one at a time
        for (Patient patient : patientList) {

            // Compare the entered NIC with the current patient's NIC
            if (patient.getNic().equalsIgnoreCase(nic)) {
                return patient;
            }
        }

        // Return null when the patient is not found
        return null;
    }

    /**
     * Displays all patients from the linked list in the JTable.
     */
    private void displayPatients() {

        // Get the existing model of the patient table
        DefaultTableModel model
                = (DefaultTableModel) tblPatients.getModel();

        // Remove all existing rows from the table
        model.setRowCount(0);

        // Add every patient from the linked list to the table
        for (Patient patient : patientList) {

            model.addRow(new Object[]{
                patient.getNic(),
                patient.getLastName(),
                patient.getFirstName(),
                patient.getDateOfBirth(),
                patient.getHomeAddress(),
                patient.getContactNumber()
            });
        }
    }

    /**
     * Displays one searched patient in the JTable.
     */
    private void displayOnePatient(Patient patient) {

        DefaultTableModel model
                = (DefaultTableModel) tblPatients.getModel();

        // Remove the previous rows
        model.setRowCount(0);

        // Add only the patient that was found
        model.addRow(new Object[]{
            patient.getNic(),
            patient.getLastName(),
            patient.getFirstName(),
            patient.getDateOfBirth(),
            patient.getHomeAddress(),
            patient.getContactNumber()
        });
    }

    /**
     * Places the selected patient's information in the text fields.
     */
    private void fillPatientFields(Patient patient) {

        txtPatientNic.setText(patient.getNic());
        txtPatientLastName.setText(patient.getLastName());
        txtPatientFirstName.setText(patient.getFirstName());
        txtPatientDob.setText(patient.getDateOfBirth());
        txtPatientAddress.setText(patient.getHomeAddress());
        txtPatientContact.setText(patient.getContactNumber());
    }

    /**
     * Clears all patient text fields.
     */
    private void clearPatientFields() {

        txtPatientNic.setText("");
        txtPatientLastName.setText("");
        txtPatientFirstName.setText("");
        txtPatientDob.setText("");
        txtPatientAddress.setText("");
        txtPatientContact.setText("");

        // Remove the selection from the table
        tblPatients.clearSelection();

        // No patient is currently selected
        selectedPatientNic = "";

        // Place the typing cursor in the NIC field
        txtPatientNic.requestFocus();
    }

    /**
     * Checks the information entered in the patient fields.
     */
    private boolean validatePatientFields() {

        String nic = txtPatientNic.getText().trim();
        String lastName = txtPatientLastName.getText().trim();
        String firstName = txtPatientFirstName.getText().trim();
        String dob = txtPatientDob.getText().trim();
        String address = txtPatientAddress.getText().trim();
        String contact = txtPatientContact.getText().trim();

        // Check whether any field is empty
        if (nic.isEmpty()
                || lastName.isEmpty()
                || firstName.isEmpty()
                || dob.isEmpty()
                || address.isEmpty()
                || contact.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,"Please complete all patient fields.","Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        // Contact number should contain numbers only
        try {
            Long.parseLong(contact);
        } catch (NumberFormatException exception) {

            JOptionPane.showMessageDialog(
                    this,
                    "The contact number must contain numbers only.",
                    "Invalid Contact Number",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        // Check the reasonable length of the contact number
        if (contact.length() < 7 || contact.length() > 15) {

            JOptionPane.showMessageDialog(
                    this,
                    "The contact number must contain between 7 and 15 digits.",
                    "Invalid Contact Number",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        // Check the basic dd/MM/yyyy date format
        if (dob.length() != 10
                || dob.charAt(2) != '/'
                || dob.charAt(5) != '/') {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter the date of birth using dd/MM/yyyy.",
                    "Invalid Date Format",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        return true;
    }
    /**
 * Searches for a doctor using the doctor's ID.
 * This method uses the linear search algorithm.
 */
private Doctor searchDoctorById(String doctorId) {

    // Check each doctor object one at a time
    for (Doctor doctor : doctorList) {

        // Compare the entered ID with the current doctor's ID
        if (doctor.getDoctorId().equalsIgnoreCase(doctorId)) {
            return doctor;
        }
    }

    // Return null when the doctor is not found
    return null;
}

/**
 * Displays all doctors from the linked list in the JTable.
 */
private void displayDoctors() {

    // Get the existing table model
    DefaultTableModel model
            = (DefaultTableModel) tblDoctors.getModel();

    // Remove all rows currently displayed
    model.setRowCount(0);

    // Add each doctor from the linked list to the table
    for (Doctor doctor : doctorList) {

        model.addRow(new Object[]{
            doctor.getDoctorId(),
            doctor.getLastName(),
            doctor.getFirstName(),
            doctor.getHomeAddress(),
            doctor.getContactNumber()
        });
    }
}

/**
 * Displays only one searched doctor in the JTable.
 */
private void displayOneDoctor(Doctor doctor) {

    DefaultTableModel model
            = (DefaultTableModel) tblDoctors.getModel();

    // Remove all existing table rows
    model.setRowCount(0);

    // Add only the doctor that was found
    model.addRow(new Object[]{
        doctor.getDoctorId(),
        doctor.getLastName(),
        doctor.getFirstName(),
        doctor.getHomeAddress(),
        doctor.getContactNumber()
    });
}

/**
 * Places the selected doctor's information in the text fields.
 */
private void fillDoctorFields(Doctor doctor) {

    txtDoctorId.setText(doctor.getDoctorId());
    txtDoctorLastName.setText(doctor.getLastName());
    txtDoctorFirstName.setText(doctor.getFirstName());
    txtDoctorAddress.setText(doctor.getHomeAddress());
    txtDoctorContact.setText(doctor.getContactNumber());
}

/**
 * Clears all doctor text fields.
 */
private void clearDoctorFields() {

    txtDoctorId.setText("");
    txtDoctorLastName.setText("");
    txtDoctorFirstName.setText("");
    txtDoctorAddress.setText("");
    txtDoctorContact.setText("");

    // Remove the current table selection
    tblDoctors.clearSelection();

    // No doctor is currently selected
    selectedDoctorId = "";

    // Place the cursor inside the Doctor ID field
    txtDoctorId.requestFocus();
}

/**
 * Checks the information entered in the doctor fields.
 */
private boolean validateDoctorFields() {

    String doctorId = txtDoctorId.getText().trim();
    String lastName = txtDoctorLastName.getText().trim();
    String firstName = txtDoctorFirstName.getText().trim();
    String address = txtDoctorAddress.getText().trim();
    String contact = txtDoctorContact.getText().trim();

    // Check whether any doctor field is empty
    if (doctorId.isEmpty()
            || lastName.isEmpty()
            || firstName.isEmpty()
            || address.isEmpty()
            || contact.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please complete all doctor fields.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Contact number must contain numbers only
    try {
        Long.parseLong(contact);

    } catch (NumberFormatException exception) {

        JOptionPane.showMessageDialog(
                this,
                "The contact number must contain numbers only.",
                "Invalid Contact Number",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Check the reasonable length of the contact number
    if (contact.length() < 7 || contact.length() > 15) {

        JOptionPane.showMessageDialog(
                this,
                "The contact number must contain between 7 and 15 digits.",
                "Invalid Contact Number",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    return true;
}

/**
 * Generates the next consultation ID automatically.
 * Examples: C001, C002 and C003.
 */
private String generateConsultationId() {

    // The next number is based on the number of consultations
    int nextNumber = consultationList.size() + 1;

    // Add zeros before the number
    return String.format("C%03d", nextNumber);
}

/**
 * Displays the next automatic ID in the Consultation ID field.
 */
private void updateNextConsultationId() {

    txtConsultationId.setText(generateConsultationId());
}

/**
 * Loads all registered Patient NICs and Doctor IDs
 * into the consultation combo boxes.
 */
private void refreshConsultationLists() {

    // Remove the previous Patient items
    cmbConsultationPatient.removeAllItems();

    // Add an instruction as the first item
    cmbConsultationPatient.addItem("Select Patient");

    // Add every registered Patient NIC
    for (Patient patient : patientList) {
        cmbConsultationPatient.addItem(patient.getNic());
    }

    // Remove the previous Doctor items
    cmbConsultationDoctor.removeAllItems();

    // Add an instruction as the first item
    cmbConsultationDoctor.addItem("Select Doctor");

    // Add every registered Doctor ID
    for (Doctor doctor : doctorList) {
        cmbConsultationDoctor.addItem(doctor.getDoctorId());
    }
}

/**
 * Searches for a consultation using the Consultation ID.
 * This method uses the linear search algorithm.
 */
private Consultation searchConsultationById(String consultationId) {

    // Check each consultation object one at a time
    for (Consultation consultation : consultationList) {

        // Compare the entered ID with the current consultation ID
        if (consultation.getConsultationId()
                .equalsIgnoreCase(consultationId)) {

            return consultation;
        }
    }

    // Return null when the consultation is not found
    return null;
}

/**
 * Displays all consultations from the linked list in the JTable.
 */
private void displayConsultations() {

    // Get the existing model of the Consultation table
    DefaultTableModel model
            = (DefaultTableModel) tblConsultations.getModel();

    // Remove all rows currently displayed
    model.setRowCount(0);

    // Add each consultation from the linked list
    for (Consultation consultation : consultationList) {

        model.addRow(new Object[]{
            consultation.getConsultationId(),
            consultation.getConsultationDate(),
            consultation.getDoctorId(),
            consultation.getPatientNic(),
            consultation.getRemarks()
        });
    }
}

/**
 * Displays only one searched consultation in the JTable.
 */
private void displayOneConsultation(Consultation consultation) {

    DefaultTableModel model
            = (DefaultTableModel) tblConsultations.getModel();

    // Remove all existing table rows
    model.setRowCount(0);

    // Add only the consultation that was found
    model.addRow(new Object[]{
        consultation.getConsultationId(),
        consultation.getConsultationDate(),
        consultation.getDoctorId(),
        consultation.getPatientNic(),
        consultation.getRemarks()
    });
}

/**
 * Displays a consultation's information in the form fields.
 */
private void fillConsultationFields(Consultation consultation) {

    txtConsultationId.setText(
            consultation.getConsultationId()
    );

    txtConsultationDate.setText(
            consultation.getConsultationDate()
    );

    cmbConsultationPatient.setSelectedItem(
            consultation.getPatientNic()
    );

    cmbConsultationDoctor.setSelectedItem(
            consultation.getDoctorId()
    );

    txtConsultationRemarks.setText(
            consultation.getRemarks()
    );
}

/**
 * Clears the Consultation fields and prepares the next ID.
 */
private void clearConsultationFields() {

    // Clear the date and remarks
    txtConsultationDate.setText("");
    txtConsultationRemarks.setText("");

    // Return the combo boxes to their first items
    if (cmbConsultationPatient.getItemCount() > 0) {
        cmbConsultationPatient.setSelectedIndex(0);
    }

    if (cmbConsultationDoctor.getItemCount() > 0) {
        cmbConsultationDoctor.setSelectedIndex(0);
    }

    // Remove the table selection
    tblConsultations.clearSelection();

    // Display the next available Consultation ID
    updateNextConsultationId();

    // Place the cursor in the date field
    txtConsultationDate.requestFocus();
}

/**
 * Checks the information entered in the Consultation form.
 */
private boolean validateConsultationFields() {

    String date = txtConsultationDate.getText().trim();
    String remarks = txtConsultationRemarks.getText().trim();

    // Check whether the date is empty
    if (date.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter the consultation date.",
                "Missing Date",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Check the basic dd/MM/yyyy date format
    if (date.length() != 10
            || date.charAt(2) != '/'
            || date.charAt(5) != '/') {

        JOptionPane.showMessageDialog(
                this,
                "Enter the consultation date using dd/MM/yyyy.",
                "Invalid Date Format",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Check whether a Patient was selected
    if (cmbConsultationPatient.getSelectedIndex() <= 0) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a patient.",
                "Patient Not Selected",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Check whether a Doctor was selected
    if (cmbConsultationDoctor.getSelectedIndex() <= 0) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a doctor.",
                "Doctor Not Selected",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Check whether the remarks field is empty
    if (remarks.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter the consultation remarks.",
                "Missing Remarks",
                JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    return true;
    
    
}

/**
 * Checks whether a patient is already used
 * in one or more consultations.
 */
private boolean patientHasConsultation(String patientNic) {

    // Check every consultation one at a time
    for (Consultation consultation : consultationList) {

        // Compare the consultation Patient NIC
        // with the Patient NIC being checked
        if (consultation.getPatientNic()
                .equalsIgnoreCase(patientNic)) {

            return true;
        }
    }

    // The Patient NIC was not found in any consultation
    return false;
}

/**
 * Checks whether a doctor is already used
 * in one or more consultations.
 */
private boolean doctorHasConsultation(String doctorId) {

    // Check every consultation one at a time
    for (Consultation consultation : consultationList) {

        // Compare the consultation Doctor ID
        // with the Doctor ID being checked
        if (consultation.getDoctorId()
                .equalsIgnoreCase(doctorId)) {

            return true;
        }
    }

    // The Doctor ID was not found in any consultation
    return false;
}

/**
 * Updates a Patient NIC inside existing consultations.
 * This is used when a Patient NIC is modified.
 */
private void updatePatientNicInConsultations(
        String oldNic, String newNic) {

    // Check every consultation
    for (Consultation consultation : consultationList) {

        // Find consultations that use the old Patient NIC
        if (consultation.getPatientNic()
                .equalsIgnoreCase(oldNic)) {

            // Replace the old NIC with the new NIC
            consultation.setPatientNic(newNic);
        }
    }
}

/**
 * Updates a Doctor ID inside existing consultations.
 * This is used when a Doctor ID is modified.
 */
private void updateDoctorIdInConsultations(
        String oldDoctorId, String newDoctorId) {

    // Check every consultation
    for (Consultation consultation : consultationList) {

        // Find consultations that use the old Doctor ID
        if (consultation.getDoctorId()
                .equalsIgnoreCase(oldDoctorId)) {

            // Replace the old ID with the new Doctor ID
            consultation.setDoctorId(newDoctorId);
        }
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        tabbedPaneMain = new javax.swing.JTabbedPane();
        pnlPatient = new javax.swing.JPanel();
        pnlPatientDetails = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtPatientNic = new javax.swing.JTextField();
        txtPatientLastName = new javax.swing.JTextField();
        txtPatientFirstName = new javax.swing.JTextField();
        txtPatientDob = new javax.swing.JTextField();
        txtPatientAddress = new javax.swing.JTextField();
        txtPatientContact = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        btnAddPatient = new javax.swing.JButton();
        btnUpdatePatient = new javax.swing.JButton();
        btnDeletePatient = new javax.swing.JButton();
        btnClearPatient = new javax.swing.JButton();
        pnlPatientSearch = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        txtSearchPatient = new javax.swing.JTextField();
        btnSearchPatient = new javax.swing.JButton();
        btnShowAllPatients = new javax.swing.JButton();
        pnlPatientRecords = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPatients = new javax.swing.JTable();
        pnlDoctor = new javax.swing.JPanel();
        pnlDoctorDetails = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtDoctorId = new javax.swing.JTextField();
        txtDoctorLastName = new javax.swing.JTextField();
        txtDoctorFirstName = new javax.swing.JTextField();
        txtDoctorAddress = new javax.swing.JTextField();
        txtDoctorContact = new javax.swing.JTextField();
        btnAddDoctor = new javax.swing.JButton();
        btnUpdateDoctor = new javax.swing.JButton();
        btnDeleteDoctor = new javax.swing.JButton();
        btnClearDoctor = new javax.swing.JButton();
        pnlDoctorSearch = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        txtSearchDoctor = new javax.swing.JTextField();
        btnSearchDoctor = new javax.swing.JButton();
        btnShowAllDoctors = new javax.swing.JButton();
        pnlDoctorRecords = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDoctors = new javax.swing.JTable();
        pnlConsultation = new javax.swing.JPanel();
        pnlConsultationDetails = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        txtConsultationId = new javax.swing.JTextField();
        txtConsultationDate = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        cmbConsultationPatient = new javax.swing.JComboBox<>();
        cmbConsultationDoctor = new javax.swing.JComboBox<>();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtConsultationRemarks = new javax.swing.JTextArea();
        btnClearConsultation = new javax.swing.JButton();
        btnAddConsultation = new javax.swing.JButton();
        btnRefreshConsultationLists = new javax.swing.JButton();
        pnlConsultationSearch = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        txtSearchConsultation = new javax.swing.JTextField();
        btnSearchConsultation = new javax.swing.JButton();
        btnShowAllConsultations = new javax.swing.JButton();
        pnlConsultationRecords = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblConsultations = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "MediClinic Consultation System", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 18))); // NOI18N

        pnlPatientDetails.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Patient Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel1.setText("Patient NIC:");

        jLabel2.setText("Last  Name:");

        jLabel3.setText("First Name:");

        jLabel4.setText("Date of Birth:");

        jLabel5.setText("Home Address:");

        jLabel6.setText("Contact Number:");

        txtPatientNic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPatientNicActionPerformed(evt);
            }
        });

        jLabel7.setText("dd/MM/yyyy");

        btnAddPatient.setText("Add Patient");
        btnAddPatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddPatientActionPerformed(evt);
            }
        });

        btnUpdatePatient.setText("Update Patient");
        btnUpdatePatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdatePatientActionPerformed(evt);
            }
        });

        btnDeletePatient.setText("Delete Patient");
        btnDeletePatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletePatientActionPerformed(evt);
            }
        });

        btnClearPatient.setText("Clear");
        btnClearPatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearPatientActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlPatientDetailsLayout = new javax.swing.GroupLayout(pnlPatientDetails);
        pnlPatientDetails.setLayout(pnlPatientDetailsLayout);
        pnlPatientDetailsLayout.setHorizontalGroup(
            pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPatientDetailsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnAddPatient, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlPatientDetailsLayout.createSequentialGroup()
                        .addGroup(pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtPatientDob)
                            .addComponent(txtPatientAddress)
                            .addComponent(txtPatientContact)
                            .addComponent(txtPatientNic, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPatientLastName)
                            .addComponent(txtPatientFirstName))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel7)
                        .addGap(549, 549, 549))
                    .addGroup(pnlPatientDetailsLayout.createSequentialGroup()
                        .addComponent(btnUpdatePatient)
                        .addGap(18, 18, 18)
                        .addComponent(btnDeletePatient)
                        .addGap(18, 18, 18)
                        .addComponent(btnClearPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        pnlPatientDetailsLayout.setVerticalGroup(
            pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPatientDetailsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtPatientNic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtPatientLastName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtPatientFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtPatientDob, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtPatientAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtPatientContact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlPatientDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddPatient)
                    .addComponent(btnUpdatePatient)
                    .addComponent(btnDeletePatient)
                    .addComponent(btnClearPatient))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlPatientSearch.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Search Patient", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel8.setText("Enter Patient NIC:");

        btnSearchPatient.setText("Search");
        btnSearchPatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchPatientActionPerformed(evt);
            }
        });

        btnShowAllPatients.setText("Show All");
        btnShowAllPatients.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowAllPatientsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlPatientSearchLayout = new javax.swing.GroupLayout(pnlPatientSearch);
        pnlPatientSearch.setLayout(pnlPatientSearchLayout);
        pnlPatientSearchLayout.setHorizontalGroup(
            pnlPatientSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPatientSearchLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(txtSearchPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSearchPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnShowAllPatients)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlPatientSearchLayout.setVerticalGroup(
            pnlPatientSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPatientSearchLayout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(pnlPatientSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtSearchPatient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearchPatient)
                    .addComponent(btnShowAllPatients))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        pnlPatientRecords.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Patient Records", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        tblPatients.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Patient NIC", "Last Name", "First Name", "Date of Birth", "Home Address", "Contact Number"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPatients.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPatientsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblPatients);
        if (tblPatients.getColumnModel().getColumnCount() > 0) {
            tblPatients.getColumnModel().getColumn(0).setResizable(false);
            tblPatients.getColumnModel().getColumn(1).setResizable(false);
            tblPatients.getColumnModel().getColumn(2).setResizable(false);
            tblPatients.getColumnModel().getColumn(3).setResizable(false);
            tblPatients.getColumnModel().getColumn(4).setResizable(false);
            tblPatients.getColumnModel().getColumn(5).setResizable(false);
        }

        javax.swing.GroupLayout pnlPatientRecordsLayout = new javax.swing.GroupLayout(pnlPatientRecords);
        pnlPatientRecords.setLayout(pnlPatientRecordsLayout);
        pnlPatientRecordsLayout.setHorizontalGroup(
            pnlPatientRecordsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPatientRecordsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        pnlPatientRecordsLayout.setVerticalGroup(
            pnlPatientRecordsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPatientRecordsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 231, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnlPatientLayout = new javax.swing.GroupLayout(pnlPatient);
        pnlPatient.setLayout(pnlPatientLayout);
        pnlPatientLayout.setHorizontalGroup(
            pnlPatientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlPatientDetails, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlPatientSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlPatientLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlPatientRecords, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlPatientLayout.setVerticalGroup(
            pnlPatientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPatientLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlPatientDetails, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlPatientSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlPatientRecords, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tabbedPaneMain.addTab("Patient", pnlPatient);

        pnlDoctorDetails.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Doctor Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel9.setText("Doctor ID:");

        jLabel10.setText("Last Name:");

        jLabel11.setText("First Name:");

        jLabel12.setText("Home Address:");

        jLabel13.setText("Contact Number:");

        btnAddDoctor.setText("Add Doctor");
        btnAddDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddDoctorActionPerformed(evt);
            }
        });

        btnUpdateDoctor.setText("Update Doctor");
        btnUpdateDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateDoctorActionPerformed(evt);
            }
        });

        btnDeleteDoctor.setText("Delete Doctor");
        btnDeleteDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteDoctorActionPerformed(evt);
            }
        });

        btnClearDoctor.setText("Clear");
        btnClearDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearDoctorActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlDoctorDetailsLayout = new javax.swing.GroupLayout(pnlDoctorDetails);
        pnlDoctorDetails.setLayout(pnlDoctorDetailsLayout);
        pnlDoctorDetailsLayout.setHorizontalGroup(
            pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDoctorDetailsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnAddDoctor, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDoctorDetailsLayout.createSequentialGroup()
                        .addComponent(btnUpdateDoctor)
                        .addGap(18, 18, 18)
                        .addComponent(btnDeleteDoctor)
                        .addGap(18, 18, 18)
                        .addComponent(btnClearDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtDoctorId)
                        .addComponent(txtDoctorLastName)
                        .addComponent(txtDoctorFirstName)
                        .addComponent(txtDoctorAddress)
                        .addComponent(txtDoctorContact, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlDoctorDetailsLayout.setVerticalGroup(
            pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDoctorDetailsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtDoctorId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtDoctorLastName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtDoctorFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtDoctorAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(txtDoctorContact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlDoctorDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddDoctor)
                    .addComponent(btnUpdateDoctor)
                    .addComponent(btnDeleteDoctor)
                    .addComponent(btnClearDoctor))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlDoctorSearch.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Search Doctor", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel14.setText("Enter Doctor ID:");

        btnSearchDoctor.setText("Search");
        btnSearchDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchDoctorActionPerformed(evt);
            }
        });

        btnShowAllDoctors.setText("Show All");
        btnShowAllDoctors.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowAllDoctorsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlDoctorSearchLayout = new javax.swing.GroupLayout(pnlDoctorSearch);
        pnlDoctorSearch.setLayout(pnlDoctorSearchLayout);
        pnlDoctorSearchLayout.setHorizontalGroup(
            pnlDoctorSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDoctorSearchLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtSearchDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSearchDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnShowAllDoctors, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(397, Short.MAX_VALUE))
        );
        pnlDoctorSearchLayout.setVerticalGroup(
            pnlDoctorSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDoctorSearchLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDoctorSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(txtSearchDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearchDoctor)
                    .addComponent(btnShowAllDoctors))
                .addContainerGap(44, Short.MAX_VALUE))
        );

        pnlDoctorRecords.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Doctor Records", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        tblDoctors.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Doctor ID", "Last Name", "First Name", "Home Address", "Contact Number"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDoctors.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDoctorsMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblDoctors);
        if (tblDoctors.getColumnModel().getColumnCount() > 0) {
            tblDoctors.getColumnModel().getColumn(0).setResizable(false);
            tblDoctors.getColumnModel().getColumn(1).setResizable(false);
            tblDoctors.getColumnModel().getColumn(2).setResizable(false);
            tblDoctors.getColumnModel().getColumn(3).setResizable(false);
            tblDoctors.getColumnModel().getColumn(4).setResizable(false);
        }

        javax.swing.GroupLayout pnlDoctorRecordsLayout = new javax.swing.GroupLayout(pnlDoctorRecords);
        pnlDoctorRecords.setLayout(pnlDoctorRecordsLayout);
        pnlDoctorRecordsLayout.setHorizontalGroup(
            pnlDoctorRecordsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDoctorRecordsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2))
        );
        pnlDoctorRecordsLayout.setVerticalGroup(
            pnlDoctorRecordsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout pnlDoctorLayout = new javax.swing.GroupLayout(pnlDoctor);
        pnlDoctor.setLayout(pnlDoctorLayout);
        pnlDoctorLayout.setHorizontalGroup(
            pnlDoctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDoctorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDoctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlDoctorRecords, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlDoctorDetails, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlDoctorSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        pnlDoctorLayout.setVerticalGroup(
            pnlDoctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDoctorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlDoctorDetails, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlDoctorSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlDoctorRecords, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(107, Short.MAX_VALUE))
        );

        tabbedPaneMain.addTab("Doctor", pnlDoctor);

        jLabel15.setText("Consultation ID:");

        jLabel16.setText("Consultation Date:");

        jLabel17.setText("Patient NIC:");

        jLabel18.setText("Doctor ID:");

        jLabel19.setText("Remarks:");

        txtConsultationId.setEditable(false);

        jLabel20.setText("dd/MM/yyyy");

        txtConsultationRemarks.setColumns(20);
        txtConsultationRemarks.setLineWrap(true);
        txtConsultationRemarks.setRows(5);
        txtConsultationRemarks.setWrapStyleWord(true);
        jScrollPane3.setViewportView(txtConsultationRemarks);

        btnClearConsultation.setText("Clear");
        btnClearConsultation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearConsultationActionPerformed(evt);
            }
        });

        btnAddConsultation.setText("Add Consultation");
        btnAddConsultation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddConsultationActionPerformed(evt);
            }
        });

        btnRefreshConsultationLists.setText("Refresh Lists");
        btnRefreshConsultationLists.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshConsultationListsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlConsultationDetailsLayout = new javax.swing.GroupLayout(pnlConsultationDetails);
        pnlConsultationDetails.setLayout(pnlConsultationDetailsLayout);
        pnlConsultationDetailsLayout.setHorizontalGroup(
            pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultationDetailsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAddConsultation))
                .addGroup(pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlConsultationDetailsLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlConsultationDetailsLayout.createSequentialGroup()
                                .addGroup(pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtConsultationId)
                                    .addComponent(txtConsultationDate, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addComponent(jLabel20))
                            .addComponent(cmbConsultationPatient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbConsultationDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlConsultationDetailsLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(btnClearConsultation, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44)
                        .addComponent(btnRefreshConsultationLists, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlConsultationDetailsLayout.setVerticalGroup(
            pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultationDetailsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(txtConsultationId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(txtConsultationDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(cmbConsultationPatient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(cmbConsultationDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel19)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlConsultationDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnClearConsultation)
                    .addComponent(btnRefreshConsultationLists)
                    .addComponent(btnAddConsultation))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlConsultationSearch.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Search Consultation", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel21.setText("Enter Consultation ID:");

        btnSearchConsultation.setText("Search");
        btnSearchConsultation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchConsultationActionPerformed(evt);
            }
        });

        btnShowAllConsultations.setText("Show All");
        btnShowAllConsultations.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowAllConsultationsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlConsultationSearchLayout = new javax.swing.GroupLayout(pnlConsultationSearch);
        pnlConsultationSearch.setLayout(pnlConsultationSearchLayout);
        pnlConsultationSearchLayout.setHorizontalGroup(
            pnlConsultationSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultationSearchLayout.createSequentialGroup()
                .addComponent(jLabel21)
                .addGap(18, 18, 18)
                .addComponent(txtSearchConsultation, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSearchConsultation, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnShowAllConsultations, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlConsultationSearchLayout.setVerticalGroup(
            pnlConsultationSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultationSearchLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlConsultationSearchLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21)
                    .addComponent(txtSearchConsultation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearchConsultation)
                    .addComponent(btnShowAllConsultations))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        pnlConsultationRecords.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Consultation Records", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        tblConsultations.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Consultation ID", "Consultation Date", "Doctor ID", "Patient NIC", "Remarks"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblConsultations.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblConsultationsMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tblConsultations);
        if (tblConsultations.getColumnModel().getColumnCount() > 0) {
            tblConsultations.getColumnModel().getColumn(0).setResizable(false);
            tblConsultations.getColumnModel().getColumn(1).setResizable(false);
            tblConsultations.getColumnModel().getColumn(2).setResizable(false);
            tblConsultations.getColumnModel().getColumn(3).setResizable(false);
            tblConsultations.getColumnModel().getColumn(4).setResizable(false);
        }

        javax.swing.GroupLayout pnlConsultationRecordsLayout = new javax.swing.GroupLayout(pnlConsultationRecords);
        pnlConsultationRecords.setLayout(pnlConsultationRecordsLayout);
        pnlConsultationRecordsLayout.setHorizontalGroup(
            pnlConsultationRecordsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultationRecordsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 918, Short.MAX_VALUE))
        );
        pnlConsultationRecordsLayout.setVerticalGroup(
            pnlConsultationRecordsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 312, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout pnlConsultationLayout = new javax.swing.GroupLayout(pnlConsultation);
        pnlConsultation.setLayout(pnlConsultationLayout);
        pnlConsultationLayout.setHorizontalGroup(
            pnlConsultationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultationLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlConsultationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlConsultationRecords, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlConsultationSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlConsultationDetails, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        pnlConsultationLayout.setVerticalGroup(
            pnlConsultationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultationLayout.createSequentialGroup()
                .addComponent(pnlConsultationDetails, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlConsultationSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlConsultationRecords, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tabbedPaneMain.addTab("Consultation", pnlConsultation);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabbedPaneMain)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabbedPaneMain, javax.swing.GroupLayout.PREFERRED_SIZE, 706, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 15, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtPatientNicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPatientNicActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPatientNicActionPerformed

    private void btnAddPatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddPatientActionPerformed
        // TODO add your handling code here:
          // Stop the operation if validation fails
        if (!validatePatientFields()) {
            return;
        }

        // Read the information entered by the user
        String nic = txtPatientNic.getText().trim();
        String lastName = txtPatientLastName.getText().trim();
        String firstName = txtPatientFirstName.getText().trim();
        String dob = txtPatientDob.getText().trim();
        String address = txtPatientAddress.getText().trim();
        String contact = txtPatientContact.getText().trim();

        // Use linear search to check whether the NIC already exists
        Patient existingPatient = searchPatientByNic(nic);

        if (existingPatient != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "A patient with this NIC already exists.",
                    "Duplicate Patient",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Create a new Patient object
        Patient patient = new Patient(
                nic,
                lastName,
                firstName,
                dob,
                address,
                contact
        );

        // Add the patient object to the linked list
        patientList.add(patient);

        // Refresh the table
        displayPatients();
        
        // Refresh Patient NICs in the Consultation combo box
refreshConsultationLists();

        // Clear the fields
        clearPatientFields();

        JOptionPane.showMessageDialog(
                this,
                "Patient added successfully."
        );
    }//GEN-LAST:event_btnAddPatientActionPerformed

    private void tblPatientsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPatientsMouseClicked
        // TODO add your handling code here:
          // Get the row selected by the user
        int selectedRow = tblPatients.getSelectedRow();

        if (selectedRow >= 0) {

            // Read the patient's NIC from the selected row
            selectedPatientNic
                    = tblPatients.getValueAt(selectedRow, 0).toString();

            // Find the complete patient object in the linked list
            Patient patient
                    = searchPatientByNic(selectedPatientNic);

            if (patient != null) {

                // Display the patient's information in the fields
                fillPatientFields(patient);
            }
        }
    }//GEN-LAST:event_tblPatientsMouseClicked

    private void btnUpdatePatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdatePatientActionPerformed
        // TODO add your handling code here:
          // The user must first select or search for a patient
        if (selectedPatientNic.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a patient from the table first.",
                    "No Patient Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Stop the operation if validation fails
        if (!validatePatientFields()) {
            return;
        }

        // Find the originally selected patient
        Patient patient
                = searchPatientByNic(selectedPatientNic);

        if (patient == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "The selected patient could not be found."
            );

            return;
        }

        // Read the new information
        String newNic = txtPatientNic.getText().trim();
        String newLastName
                = txtPatientLastName.getText().trim();
        String newFirstName
                = txtPatientFirstName.getText().trim();
        String newDob = txtPatientDob.getText().trim();
        String newAddress
                = txtPatientAddress.getText().trim();
        String newContact
                = txtPatientContact.getText().trim();

        // Check whether the new NIC belongs to another patient
        Patient duplicatePatient
                = searchPatientByNic(newNic);

        if (duplicatePatient != null
                && duplicatePatient != patient) {

            JOptionPane.showMessageDialog(
                    this,
                    "Another patient is already using this NIC.",
                    "Duplicate NIC",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

       // Keep the old NIC before changing it
String oldNic = patient.getNic();

// Modify the existing Patient object
patient.setNic(newNic);
patient.setLastName(newLastName);
patient.setFirstName(newFirstName);
patient.setDateOfBirth(newDob);
patient.setHomeAddress(newAddress);
patient.setContactNumber(newContact);

// Check whether the Patient NIC was changed
if (!oldNic.equalsIgnoreCase(newNic)) {

    // Update the NIC in existing consultation records
    updatePatientNicInConsultations(oldNic, newNic);
}

// Refresh the Patient table
displayPatients();

// Refresh the Consultation table
displayConsultations();

// Reload Patient NICs in the Consultation combo box
refreshConsultationLists();

// Clear the Patient fields
clearPatientFields();

JOptionPane.showMessageDialog(
        this,
        "Patient updated successfully."
);
    }//GEN-LAST:event_btnUpdatePatientActionPerformed

    private void btnDeletePatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeletePatientActionPerformed
        // TODO add your handling code here:
            // A patient must first be selected
        if (selectedPatientNic.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a patient from the table first.",
                    "No Patient Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Find the patient in the linked list
        Patient patient
                = searchPatientByNic(selectedPatientNic);

        if (patient == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "The selected patient could not be found."
            );

            return;
        }
        // Do not delete a Patient who has a Consultation record
if (patientHasConsultation(patient.getNic())) {

    JOptionPane.showMessageDialog(
            this,
            "This patient cannot be deleted because "
            + "the patient has an existing consultation.",
            "Patient Used in Consultation",
            JOptionPane.WARNING_MESSAGE
    );

    return;
}

        // Ask for confirmation before deletion
        int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this patient?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {

            // Remove the patient object from the linked list
            patientList.remove(patient);

            // Refresh the table
            displayPatients();
            
            // Refresh Patient NICs in the Consultation combo box
            refreshConsultationLists();

            // Clear the fields
            clearPatientFields();

            JOptionPane.showMessageDialog(
                    this,
                    "Patient deleted successfully."
            );
        }
    }//GEN-LAST:event_btnDeletePatientActionPerformed

    private void btnClearPatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearPatientActionPerformed
        // TODO add your handling code here:
          // Clear all patient fields
        clearPatientFields();
    }//GEN-LAST:event_btnClearPatientActionPerformed

    private void btnSearchPatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchPatientActionPerformed
        // TODO add your handling code here:
            // Read the NIC entered in the search field
        String searchNic
                = txtSearchPatient.getText().trim();

        if (searchNic.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter the patient NIC to search.",
                    "Search Field Empty",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Perform the linear search
        Patient patient
                = searchPatientByNic(searchNic);

        if (patient != null) {

            // Display only the patient that was found
            displayOnePatient(patient);

            // Display the information in the text fields
            fillPatientFields(patient);

            // Remember the patient for update or deletion
            selectedPatientNic = patient.getNic();

            JOptionPane.showMessageDialog(
                    this,
                    "Patient found."
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Patient not found.",
                    "Search Result",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }//GEN-LAST:event_btnSearchPatientActionPerformed

    private void btnShowAllPatientsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowAllPatientsActionPerformed
        // TODO add your handling code here:
          // Display every patient stored in the linked list
        displayPatients();

        // Clear the search field
        txtSearchPatient.setText("");

        // Clear the patient fields and current selection
        clearPatientFields();
    }//GEN-LAST:event_btnShowAllPatientsActionPerformed

    private void btnDeleteDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteDoctorActionPerformed
        // TODO add your handling code here:
        // A doctor must first be selected
if (selectedDoctorId.isEmpty()) {

    JOptionPane.showMessageDialog(
            this,
            "Please select a doctor from the table first.",
            "No Doctor Selected",
            JOptionPane.WARNING_MESSAGE
    );

    return;
}

// Find the Doctor object in the linked list
Doctor doctor = searchDoctorById(selectedDoctorId);

if (doctor == null) {

    JOptionPane.showMessageDialog(
            this,
            "The selected doctor could not be found."
    );

    return;
}

// Do not delete a Doctor who has a Consultation record
if (doctorHasConsultation(doctor.getDoctorId())) {

    JOptionPane.showMessageDialog(
            this,
            "This doctor cannot be deleted because "
            + "the doctor has an existing consultation.",
            "Doctor Used in Consultation",
            JOptionPane.WARNING_MESSAGE
    );

    return;
}

// Ask for confirmation before deleting
int answer = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to delete this doctor?",
        "Confirm Deletion",
        JOptionPane.YES_NO_OPTION
);

if (answer == JOptionPane.YES_OPTION) {

    // Remove the Doctor object from the linked list
    doctorList.remove(doctor);

    // Refresh the table
    displayDoctors();
    
    // Refresh Doctor IDs in the Consultation combo box
    refreshConsultationLists();

    // Clear the fields
    clearDoctorFields();

    JOptionPane.showMessageDialog(
            this,
            "Doctor deleted successfully."
    );
}
    }//GEN-LAST:event_btnDeleteDoctorActionPerformed

    private void btnAddDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddDoctorActionPerformed
        // TODO add your handling code here:
        // Stop the operation when validation fails
if (!validateDoctorFields()) {
    return;
}

// Read the information entered by the secretary
String doctorId = txtDoctorId.getText().trim();
String lastName = txtDoctorLastName.getText().trim();
String firstName = txtDoctorFirstName.getText().trim();
String address = txtDoctorAddress.getText().trim();
String contact = txtDoctorContact.getText().trim();

// Use linear search to check whether the Doctor ID exists
Doctor existingDoctor = searchDoctorById(doctorId);

if (existingDoctor != null) {

    JOptionPane.showMessageDialog(
            this,
            "A doctor with this ID already exists.",
            "Duplicate Doctor",
            JOptionPane.WARNING_MESSAGE
    );

    return;
}

// Create a new Doctor object
Doctor doctor = new Doctor(
        doctorId,
        lastName,
        firstName,
        address,
        contact
);

// Add the Doctor object to the linked list
doctorList.add(doctor);

// Refresh the Doctor table
displayDoctors();

// Refresh Doctor IDs in the Consultation combo box
refreshConsultationLists();

// Clear the input fields
clearDoctorFields();

JOptionPane.showMessageDialog(
        this,
        "Doctor added successfully."
);
    }//GEN-LAST:event_btnAddDoctorActionPerformed

    private void tblDoctorsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDoctorsMouseClicked
        // TODO add your handling code here:
        // Get the row selected by the secretary
int selectedRow = tblDoctors.getSelectedRow();

if (selectedRow >= 0) {

    // Get the Doctor ID from column 0 of the selected row
    selectedDoctorId
            = tblDoctors.getValueAt(selectedRow, 0).toString();

    // Search for the complete Doctor object
    Doctor doctor = searchDoctorById(selectedDoctorId);

    if (doctor != null) {

        // Display the Doctor information in the fields
        fillDoctorFields(doctor);
    }
}
    }//GEN-LAST:event_tblDoctorsMouseClicked

    private void btnUpdateDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateDoctorActionPerformed
        // TODO add your handling code here:
        // A doctor must first be selected or searched
if (selectedDoctorId.isEmpty()) {

    JOptionPane.showMessageDialog(
            this,
            "Please select a doctor from the table first.",
            "No Doctor Selected",
            JOptionPane.WARNING_MESSAGE
    );

    return;
}

// Stop the operation when validation fails
if (!validateDoctorFields()) {
    return;
}

// Find the originally selected Doctor object
Doctor doctor = searchDoctorById(selectedDoctorId);

if (doctor == null) {

    JOptionPane.showMessageDialog(
            this,
            "The selected doctor could not be found."
    );

    return;
}

// Read the new information from the fields
String newDoctorId = txtDoctorId.getText().trim();
String newLastName = txtDoctorLastName.getText().trim();
String newFirstName = txtDoctorFirstName.getText().trim();
String newAddress = txtDoctorAddress.getText().trim();
String newContact = txtDoctorContact.getText().trim();

// Check whether another doctor is using the new ID
Doctor duplicateDoctor = searchDoctorById(newDoctorId);

if (duplicateDoctor != null
        && duplicateDoctor != doctor) {

    JOptionPane.showMessageDialog(
            this,
            "Another doctor is already using this ID.",
            "Duplicate Doctor ID",
            JOptionPane.WARNING_MESSAGE
    );

    return;
}

// Keep the old Doctor ID before changing it
String oldDoctorId = doctor.getDoctorId();

// Modify the existing Doctor object
doctor.setDoctorId(newDoctorId);
doctor.setLastName(newLastName);
doctor.setFirstName(newFirstName);
doctor.setHomeAddress(newAddress);
doctor.setContactNumber(newContact);

// Check whether the Doctor ID was changed
if (!oldDoctorId.equalsIgnoreCase(newDoctorId)) {

    // Update the ID in existing consultation records
    updateDoctorIdInConsultations(
            oldDoctorId,
            newDoctorId
    );
}

// Refresh the Doctor table
displayDoctors();

// Refresh the Consultation table
displayConsultations();

// Reload Doctor IDs in the Consultation combo box
refreshConsultationLists();

// Clear the Doctor fields
clearDoctorFields();

JOptionPane.showMessageDialog(
        this,
        "Doctor updated successfully."
);
    }//GEN-LAST:event_btnUpdateDoctorActionPerformed

    private void btnClearDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearDoctorActionPerformed
        // TODO add your handling code here:
        // Clear all Doctor fields and the current selection
clearDoctorFields();
    }//GEN-LAST:event_btnClearDoctorActionPerformed

    private void btnSearchDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchDoctorActionPerformed
        // TODO add your handling code here:
        // Read the Doctor ID entered in the search field
String searchId = txtSearchDoctor.getText().trim();

// Make sure the search field is not empty
if (searchId.isEmpty()) {

    JOptionPane.showMessageDialog(
            this,
            "Please enter the Doctor ID to search.",
            "Search Field Empty",
            JOptionPane.WARNING_MESSAGE
    );

    return;
}

// Perform a linear search through the Doctor linked list
Doctor doctor = searchDoctorById(searchId);

if (doctor != null) {

    // Display only the Doctor that was found
    displayOneDoctor(doctor);

    // Display the Doctor details in the fields
    fillDoctorFields(doctor);

    // Store the Doctor ID for updating or deleting
    selectedDoctorId = doctor.getDoctorId();

    JOptionPane.showMessageDialog(
            this,
            "Doctor found."
    );

} else {

    JOptionPane.showMessageDialog(
            this,
            "Doctor not found.",
            "Search Result",
            JOptionPane.INFORMATION_MESSAGE
    );
}
    }//GEN-LAST:event_btnSearchDoctorActionPerformed

    private void btnShowAllDoctorsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowAllDoctorsActionPerformed
        // TODO add your handling code here:
        // Display every Doctor stored in the linked list
displayDoctors();

// Clear the Doctor search field
txtSearchDoctor.setText("");

// Clear the input fields and current selection
clearDoctorFields();
    }//GEN-LAST:event_btnShowAllDoctorsActionPerformed

    private void btnRefreshConsultationListsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshConsultationListsActionPerformed
        // TODO add your handling code here:
        
        // Reload registered Patient NICs and Doctor IDs
refreshConsultationLists();

// Return both combo boxes to their first items
cmbConsultationPatient.setSelectedIndex(0);
cmbConsultationDoctor.setSelectedIndex(0);

JOptionPane.showMessageDialog(
        this,
        "Patient and doctor lists refreshed successfully."
);
    }//GEN-LAST:event_btnRefreshConsultationListsActionPerformed

    private void btnAddConsultationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddConsultationActionPerformed
        // TODO add your handling code here:
        
        // Stop the operation when validation fails
if (!validateConsultationFields()) {
    return;
}

// Read the automatic Consultation ID
String consultationId
        = txtConsultationId.getText().trim();

// Read the information entered or selected
String consultationDate
        = txtConsultationDate.getText().trim();

String patientNic
        = cmbConsultationPatient
                .getSelectedItem().toString();

String doctorId
        = cmbConsultationDoctor
                .getSelectedItem().toString();

String remarks
        = txtConsultationRemarks.getText().trim();

// Check whether the Consultation ID already exists
Consultation existingConsultation
        = searchConsultationById(consultationId);

if (existingConsultation != null) {

    JOptionPane.showMessageDialog(
            this,
            "A consultation with this ID already exists.",
            "Duplicate Consultation",
            JOptionPane.WARNING_MESSAGE
    );

    return;
}

// Create a new Consultation object
Consultation consultation = new Consultation(
        consultationId,
        consultationDate,
        doctorId,
        patientNic,
        remarks
);

// Add the object to the Consultation linked list
consultationList.add(consultation);

// Refresh the Consultation table
displayConsultations();

// Clear the fields and generate the next ID
clearConsultationFields();

JOptionPane.showMessageDialog(
        this,
        "Consultation added successfully."
);
    }//GEN-LAST:event_btnAddConsultationActionPerformed

    private void btnClearConsultationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearConsultationActionPerformed
        // TODO add your handling code here:
        
        // Clear the Consultation fields
clearConsultationFields();
    }//GEN-LAST:event_btnClearConsultationActionPerformed

    private void btnSearchConsultationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchConsultationActionPerformed
        // TODO add your handling code here:
        
        // Read the Consultation ID entered by the user
String searchId
        = txtSearchConsultation.getText().trim();

// Check whether the search field is empty
if (searchId.isEmpty()) {

    JOptionPane.showMessageDialog(
            this,
            "Please enter the Consultation ID to search.",
            "Search Field Empty",
            JOptionPane.WARNING_MESSAGE
    );

    return;
}

// Perform a linear search
Consultation consultation
        = searchConsultationById(searchId);

if (consultation != null) {

    // Display only the Consultation that was found
    displayOneConsultation(consultation);

    // Display its information in the form fields
    fillConsultationFields(consultation);

    JOptionPane.showMessageDialog(
            this,
            "Consultation found."
    );

} else {

    JOptionPane.showMessageDialog(
            this,
            "Consultation not found.",
            "Search Result",
            JOptionPane.INFORMATION_MESSAGE
    );
}
    }//GEN-LAST:event_btnSearchConsultationActionPerformed

    private void btnShowAllConsultationsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowAllConsultationsActionPerformed
        // TODO add your handling code here:
        // Display every Consultation in the linked list
displayConsultations();

// Clear the search field
txtSearchConsultation.setText("");

// Clear the Consultation form
clearConsultationFields();
    }//GEN-LAST:event_btnShowAllConsultationsActionPerformed

    private void tblConsultationsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblConsultationsMouseClicked
        // TODO add your handling code here:
        
        // Get the row selected by the secretary
int selectedRow = tblConsultations.getSelectedRow();

if (selectedRow >= 0) {

    // Read the Consultation ID from column 0
    String consultationId
            = tblConsultations
                    .getValueAt(selectedRow, 0)
                    .toString();

    // Search for the complete Consultation object
    Consultation consultation
            = searchConsultationById(consultationId);

    if (consultation != null) {

        // Display the information in the form fields
        fillConsultationFields(consultation);
    }
}
    }//GEN-LAST:event_tblConsultationsMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MediClinicForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MediClinicForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MediClinicForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MediClinicForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MediClinicForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddConsultation;
    private javax.swing.JButton btnAddDoctor;
    private javax.swing.JButton btnAddPatient;
    private javax.swing.JButton btnClearConsultation;
    private javax.swing.JButton btnClearDoctor;
    private javax.swing.JButton btnClearPatient;
    private javax.swing.JButton btnDeleteDoctor;
    private javax.swing.JButton btnDeletePatient;
    private javax.swing.JButton btnRefreshConsultationLists;
    private javax.swing.JButton btnSearchConsultation;
    private javax.swing.JButton btnSearchDoctor;
    private javax.swing.JButton btnSearchPatient;
    private javax.swing.JButton btnShowAllConsultations;
    private javax.swing.JButton btnShowAllDoctors;
    private javax.swing.JButton btnShowAllPatients;
    private javax.swing.JButton btnUpdateDoctor;
    private javax.swing.JButton btnUpdatePatient;
    private javax.swing.JComboBox<String> cmbConsultationDoctor;
    private javax.swing.JComboBox<String> cmbConsultationPatient;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JPanel pnlConsultation;
    private javax.swing.JPanel pnlConsultationDetails;
    private javax.swing.JPanel pnlConsultationRecords;
    private javax.swing.JPanel pnlConsultationSearch;
    private javax.swing.JPanel pnlDoctor;
    private javax.swing.JPanel pnlDoctorDetails;
    private javax.swing.JPanel pnlDoctorRecords;
    private javax.swing.JPanel pnlDoctorSearch;
    private javax.swing.JPanel pnlPatient;
    private javax.swing.JPanel pnlPatientDetails;
    private javax.swing.JPanel pnlPatientRecords;
    private javax.swing.JPanel pnlPatientSearch;
    private javax.swing.JTabbedPane tabbedPaneMain;
    private javax.swing.JTable tblConsultations;
    private javax.swing.JTable tblDoctors;
    private javax.swing.JTable tblPatients;
    private javax.swing.JTextField txtConsultationDate;
    private javax.swing.JTextField txtConsultationId;
    private javax.swing.JTextArea txtConsultationRemarks;
    private javax.swing.JTextField txtDoctorAddress;
    private javax.swing.JTextField txtDoctorContact;
    private javax.swing.JTextField txtDoctorFirstName;
    private javax.swing.JTextField txtDoctorId;
    private javax.swing.JTextField txtDoctorLastName;
    private javax.swing.JTextField txtPatientAddress;
    private javax.swing.JTextField txtPatientContact;
    private javax.swing.JTextField txtPatientDob;
    private javax.swing.JTextField txtPatientFirstName;
    private javax.swing.JTextField txtPatientLastName;
    private javax.swing.JTextField txtPatientNic;
    private javax.swing.JTextField txtSearchConsultation;
    private javax.swing.JTextField txtSearchDoctor;
    private javax.swing.JTextField txtSearchPatient;
    // End of variables declaration//GEN-END:variables
}
