// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 2: Inheritance

public class IntercityBus extends Vehicle {

    private String company;

    // Constructor
    public IntercityBus(String registrationNumber, int capacity,
                        double baseFare, String company) {

        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    // Get company name
    public String getCompany() {
        return company;
    }

    // Display bus details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Company: " + company;
    }
}
