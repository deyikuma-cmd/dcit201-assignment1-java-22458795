// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 3: Polymorphism

public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    // Constructor
    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, double hoursWorked) {

        super(name, staffId, 0.0);

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // Calculate pay including overtime
    @Override
    public double calculatePay() {

        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }

        double normalPay = 160 * hourlyRate;
        double overtimeHours = hoursWorked - 160;
        double overtimePay = overtimeHours * hourlyRate * 1.5;

        return normalPay + overtimePay;
    }

    // Get employee role
    @Override
    public String getRole() {
        return "Hourly";
    }

    // Get hours worked
    public double getHoursWorked() {
        return hoursWorked;
    }
}
