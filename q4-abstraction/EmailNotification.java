// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {

    // Constructor
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    // Return notification channel
    @Override
    public String getChannel() {
        return "Email";
    }

    // Validate email address
    @Override
    public boolean isValidRecipient() {

        String email = getRecipient();

        if (email == null) {
            return false;
        }

        int atPosition = email.indexOf('@');
        int dotPosition = email.indexOf('.', atPosition + 1);

        return atPosition > 0
                && dotPosition > atPosition + 1
                && dotPosition < email.length() - 1;
    }

    // Email notifications are free
    @Override
    public double getCost() {
        return 0.0;
    }

    // Schedule email notification
    @Override
    public String schedule(String dateTime) {

        return "Email scheduled for "
                + getRecipient()
                + " at "
                + dateTime;
    }
}