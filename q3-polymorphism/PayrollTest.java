// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        // Create one employee of each type
        Employee[] staff = {

                new Employee("Ama Mensah", "EMP001", 3500.0),

                new HourlyEmployee("Kofi Asante", "EMP002", 20.0, 170),

                new CommissionEmployee("Akosua Boateng", "EMP003",
                        2000.0, 10000.0, 0.10),

                new Intern("Yaw Owusu", "EMP004")
        };

        // Display each employee's details
        System.out.println("=== STAFF PAYROLL ===");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Calculate total payroll
        System.out.println("\n=== TOTAL PAYROLL ===");

        System.out.printf(
                "Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff)
        );

        // Test both overloaded bonus methods
        System.out.println("\n=== BONUS CALCULATIONS ===");

        System.out.printf(
                "Default 10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0])
        );

        System.out.printf(
                "15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15)
        );

        // Describe every employee
        System.out.println("\n=== EMPLOYEE DESCRIPTIONS ===");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}