// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        // Create an array containing different vehicle types
        Vehicle[] vehicles = {

                new Vehicle("GR-1234-24", 15, 10.0),

                new Trotro("GT-4567-25", 18, 5.0, "Madina to Circle"),

                new Taxi("GE-7890-24", 15.0, true),

                new IntercityBus("AS-2345-25", 45, 20.0, "STC"),

                new VipBus("GW-6789-25", 50, 30.0, "VIP Jeoun", true)
        };

        // Distance for all vehicles
        double distance = 20.0;

        // Loop through each vehicle
        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf(
                    "Fare for %.0f km: GHS %.2f%n",
                    distance,
                    vehicle.calculateFare(distance)
            );

            System.out.println("-----------------------------");
        }
    }
}