/**
 * GeneralPractitioner - A general practitioner, inheriting from HealthProfessional.
 */
public class GeneralPractitioner extends HealthProfessional {
    // Additional instance variable
    private boolean handlesGeneralCases;
    
    // Default constructor
    public GeneralPractitioner() {
        super();
        this.handlesGeneralCases = true;
    }
    
    // Parameterized constructor
    public GeneralPractitioner(int id, String name, String specialty, boolean handlesGeneralCases) {
        super(id, name, specialty);
        this.handlesGeneralCases = handlesGeneralCases;
    }
    
    // Method to print details
    @Override
    public void printDetails() {
        System.out.println("The health professional details are:");
        super.printDetails();
        System.out.println("Handles General Cases: " + (handlesGeneralCases ? "Yes" : "No"));
    }
    
    // Getter and Setter methods
    public boolean isHandlesGeneralCases() {
        return handlesGeneralCases;
    }
    
    public void setHandlesGeneralCases(boolean handlesGeneralCases) {
        this.handlesGeneralCases = handlesGeneralCases;
    }
}