// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 3: Polymorphism

public class Payroll {

    // Calculate total payroll for all employees
    public static double totalPayroll(Employee[] staff) {

        double total = 0.0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Calculate the default 10% bonus
    public static double calculateBonus(Employee e) {

        return e.calculatePay() * 0.10;
    }

    // Calculate a bonus using a specified percentage
    public static double calculateBonus(Employee e, double percent) {

        return e.calculatePay() * percent / 100.0;
    }

    // Describe an employee based on their type
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {

            return hourly.getName()
                    + " worked "
                    + hourly.getHoursWorked()
                    + " hours.";
        }

        else if (e instanceof CommissionEmployee commission) {

            return commission.getName()
                    + " made sales of GHS "
                    + commission.getSalesTotal();
        }

        else {

            return e.getName()
                    + " is on a fixed amount.";
        }
    }
}