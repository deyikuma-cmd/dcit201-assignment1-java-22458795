// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 3: Polymorphism

public class Intern extends Employee {

    // Constructor
    public Intern(String name, String staffId) {

        super(name, staffId, 1200.0);
    }

    // Return employee role
    @Override
    public String getRole() {

        return "Intern";
    }
}