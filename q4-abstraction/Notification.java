// Name: Wumbei Ayman Saani Wumbei
// Student ID: 22467023
// Question: 4 - Abstraction

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {

        if (!isValidRecipient()) {
            return "Notification failed: Invalid recipient";
        }

        String shortMessage = message;

        if (message.length() > 30) {
            shortMessage = message.substring(0, 30) + "...";
        }

        return "Channel: " + getChannel()
                + ", Recipient: " + recipient
                + ", Message: " + shortMessage
                + ", Cost: GHS " + getCost();
    }
}
