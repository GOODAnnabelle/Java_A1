import java.util.ArrayList;

/**
 * AssignmentOne - Main class to demonstrate the functionality of the medical system.
 */
public class AssignmentOne {
    private static ArrayList<Appointment> appointments = new ArrayList<>();
    
    public static void main(String[] args) {
        // Part 3 – Using classes and objects
        // Create GeneralPractitioner objects
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Zhang", "General Medicine", true);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Li", "Family Medicine", true);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Wang", "Emergency Medicine", false);
        
        // Create Paediatrician objects
        Paediatrician ped1 = new Paediatrician(201, "Dr. Liu", "Pediatrics", true);
        Paediatrician ped2 = new Paediatrician(202, "Dr. Chen", "Neonatology", true);
        
        // Print details of all objects
        System.out.println("General Practitioners:");
        gp1.printDetails();
        System.out.println();
        gp2.printDetails();
        System.out.println();
        gp3.printDetails();
        System.out.println();
        
        System.out.println("Paediatricians:");
        ped1.printDetails();
        System.out.println();
        ped2.printDetails();
        
        System.out.println("------------------------------");
        
        // Part 5 – Collection of appointments
        // Create appointments
        createAppointment("John Smith", "13800138001", "09:00", gp1);
        createAppointment("Jane Doe", "13800138002", "10:30", gp2);
        createAppointment("Peter Jones", "13800138003", "14:00", ped1);
        createAppointment("Mary Williams", "13800138004", "16:30", ped2);
        
        // Print existing appointments
        printExistingAppointments();
        
        // Cancel an appointment
        cancelBooking("13800138002");
        
        // Print again to show the update
        printExistingAppointments();
        
        System.out.println("------------------------------");
    }
    
    /**
     * Create a new appointment and add it to the ArrayList.
     * This method demonstrates polymorphism by accepting any object of a HealthProfessional subclass.
     */
    public static void createAppointment(String patientName, String patientMobile, String preferredTimeSlot, HealthProfessional doctor) {
        // Ensure all information is complete
        if (patientName == null || patientName.isEmpty() || 
            patientMobile == null || patientMobile.isEmpty() || 
            preferredTimeSlot == null || preferredTimeSlot.isEmpty() || 
            doctor == null) {
            System.out.println("Cannot create appointment: information is incomplete");
            return;
        }
        
        // Create a new appointment and add it to the ArrayList
        Appointment appointment = new Appointment(patientName, patientMobile, preferredTimeSlot, doctor);
        appointments.add(appointment);
        System.out.println("Appointment created: " + patientName + " has an appointment with " + doctor.getName() + " at " + preferredTimeSlot);
    }
    
    /**
     * Print all appointments.
     */
    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("There are currently no appointments");
            return;
        }
        
        System.out.println("\nCurrent appointment list:");
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println("Appointment #" + (i + 1) + ":");
            appointments.get(i).printDetails();
            System.out.println();
        }
    }
    
    /**
     * Cancel an appointment using the patient's mobile number.
     */
    public static void cancelBooking(String patientMobile) {
        if (patientMobile == null || patientMobile.isEmpty()) {
            System.out.println("Cannot cancel appointment: invalid mobile number");
            return;
        }
        
        boolean found = false;
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatientMobile().equals(patientMobile)) {
                System.out.println("Cancelled appointment for " + appointments.get(i).getPatientName());
                appointments.remove(i);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("No appointment found for mobile number " + patientMobile);
        }
    }
}