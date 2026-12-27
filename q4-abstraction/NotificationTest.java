// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        // Create notification service
        NotificationService service = new NotificationService();

        // Add a valid SMS notification
        service.add(new SmsNotification(
                "0241234567",
                "Your lecture starts at 9 AM tomorrow."
        ));

        // Add a valid email notification
        service.add(new EmailNotification(
                "student@ug.edu.gh",
                "Please check your student portal for updates."
        ));

        // Add a valid push notification
        service.add(new PushNotification(
                "tok_123456789",
                "You have a new notification."
        ));

        // Add an invalid SMS notification
        service.add(new SmsNotification(
                "12345",
                "This message should fail."
        ));

        // Add an SMS longer than 160 characters
        String longMessage = "Important faculty announcement: "
                + "All students are reminded to check their course registration, "
                + "assignment deadlines, examination schedules, and official "
                + "department notices regularly throughout the semester.";

        service.add(new SmsNotification(
                "0559876543",
                longMessage
        ));

        // Send all notifications
        System.out.println("=== SENDING NOTIFICATIONS ===");

        double totalCost = service.sendAll();

        // Print total cost
        System.out.println("\n=== TOTAL COST ===");

        System.out.printf(
                "Total notification cost: GHS %.2f%n",
                totalCost
        );

        // Schedule valid notifications
        System.out.println("\n=== SCHEDULING NOTIFICATIONS ===");

        service.scheduleAll("2027-01-15 10:00");
    }
}