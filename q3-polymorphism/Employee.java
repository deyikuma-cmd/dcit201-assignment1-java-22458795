// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 3: Polymorphism

public class Employee {

    // Private fields
    private String name;
    private String staffId;
    private double monthlySalary;

    // Constructor
    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Get employee name
    public String getName() {
        return name;
    }

    // Get staff ID
    public String getStaffId() {
        return staffId;
    }

    // Calculate monthly pay
    public double calculatePay() {
        return monthlySalary;
    }

    // Get employee role
    public String getRole() {
        return "Salaried";
    }

    // Display employee details
    @Override
    public String toString() {
        return String.format(
                "%s | %s | %s | GHS %.2f",
                staffId,
                name,
                getRole(),
                calculatePay()
        );
    }
}
