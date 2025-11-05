/**
 * Paediatrician - A paediatrician, inheriting from HealthProfessional.
 */
public class Paediatrician extends HealthProfessional {
    // Additional instance variable
    private boolean specializesInChildren;
    
    // Default constructor
    public Paediatrician() {
        super();
        this.specializesInChildren = true;
    }
    
    // Parameterized constructor
    public Paediatrician(int id, String name, String specialty, boolean specializesInChildren) {
        super(id, name, specialty);
        this.specializesInChildren = specializesInChildren;
    }
    
    // Method to print details
    @Override
    public void printDetails() {
        System.out.println("The health professional details are:");
        super.printDetails();
        System.out.println("Specializes in Children: " + (specializesInChildren ? "Yes" : "No"));
    }
    
    // Getter and Setter methods
    public boolean isSpecializesInChildren() {
        return specializesInChildren;
    }
    
    public void setSpecializesInChildren(boolean specializesInChildren) {
        this.specializesInChildren = specializesInChildren;
    }
}