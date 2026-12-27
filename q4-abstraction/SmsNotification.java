// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {

    // Constructor
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    // Return notification channel
    @Override
    public String getChannel() {
        return "SMS";
    }

    // Validate Ghanaian phone number
    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    // Calculate SMS cost
    @Override
    public double getCost() {

        int messageLength = getMessage().length();

        int numberOfSms = (messageLength + 159) / 160;

        return numberOfSms * 0.05;
    }

    // Schedule SMS notification
    @Override
    public String schedule(String dateTime) {

        return "SMS scheduled for "
                + getRecipient()
                + " at "
                + dateTime;
    }
}