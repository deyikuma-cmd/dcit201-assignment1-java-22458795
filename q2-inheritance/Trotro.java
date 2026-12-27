// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 2: Inheritance

public class Trotro extends Vehicle {

    private String route;

    // Constructor
    public Trotro(String registrationNumber, int capacity,
                  double baseFare, String route) {

        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    // Calculate trotro fare
    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    // Display trotro details
    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}

