// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 4: Abstraction

public class PushNotification extends Notification {

    // Constructor
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    // Return notification channel
    @Override
    public String getChannel() {
        return "Push";
    }

    // Validate device token
    @Override
    public boolean isValidRecipient() {

        String token = getRecipient();

        return token != null
                && token.startsWith("tok_")
                && token.length() >= 12;
    }

    // Push notifications are free
    @Override
    public double getCost() {
        return 0.0;
    }
}