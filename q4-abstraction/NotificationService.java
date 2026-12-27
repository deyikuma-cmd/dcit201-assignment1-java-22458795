// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    // List to store notifications
    private List<Notification> notifications;

    // Constructor
    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add a notification to the list
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Send all notifications and calculate total cost
    public double sendAll() {

        double totalCost = 0.0;

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule valid notifications that support scheduling
    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {

                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}