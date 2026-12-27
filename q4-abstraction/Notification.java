// Name: Deana Eyram Kuma
// Student ID: 22458795
// Question 4: Abstraction

public abstract class Notification {

    // Private final fields
    private final String recipient;
    private final String message;

    // Constructor
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Getters
    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Abstract methods
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // Final send method
    public final String send() {

        if (!isValidRecipient()) {
            return "Failed: Invalid recipient " + recipient;
        }

        // Show only the first 30 characters
        String preview = message;

        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }

        return String.format(
                "%s to %s: %s | Cost: GHS %.2f",
                getChannel(),
                recipient,
                preview,
                getCost()
        );
    }
}