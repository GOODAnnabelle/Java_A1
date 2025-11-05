/**
 * Appointment - A class to store patient appointments.
 */
public class Appointment {
    // Instance variables
    private String patientName;
    private String patientMobile;
    private String preferredTimeSlot;
    private HealthProfessional doctor;
    
    // Default constructor
    public Appointment() {
        this.patientName = "Unknown";
        this.patientMobile = "Unknown";
        this.preferredTimeSlot = "Unknown";
        this.doctor = null;
    }
    
    // Parameterized constructor
    public Appointment(String patientName, String patientMobile, String preferredTimeSlot, HealthProfessional doctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.preferredTimeSlot = preferredTimeSlot;
        this.doctor = doctor;
    }
    
    // Method to print all instance variables
    public void printDetails() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Preferred Time Slot: " + preferredTimeSlot);
        System.out.println("Doctor Details:");
        if (doctor != null) {
            doctor.printDetails();
        } else {
            System.out.println("No doctor assigned");
        }
    }
    
    // Getter and Setter methods
    public String getPatientName() {
        return patientName;
    }
    
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }
    
    public String getPatientMobile() {
        return patientMobile;
    }
    
    public void setPatientMobile(String patientMobile) {
        this.patientMobile = patientMobile;
    }
    
    public String getPreferredTimeSlot() {
        return preferredTimeSlot;
    }
    
    public void setPreferredTimeSlot(String preferredTimeSlot) {
        this.preferredTimeSlot = preferredTimeSlot;
    }
    
    public HealthProfessional getDoctor() {
        return doctor;
    }
    
    public void setDoctor(HealthProfessional doctor) {
        this.doctor = doctor;
    }
}