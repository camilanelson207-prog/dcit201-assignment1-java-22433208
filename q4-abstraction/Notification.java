//Camila Awurakua Nelson
// 22433208
// Question 4: Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getChannel() {
    }

    public boolean isValidRecipient() {
    }

    public double getCost() {
    }

    public final String send() {
        String result;

        if (!isValidRecipient()) {
            return "FAILED [" + getChannel() + "]: invalid recipient ' " + recipient + "' ";
        }

        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0,30) + "...";
        }

        return getChannel() + " | " + recipient + " | " + preview + " | GHS " + getCost();

    }
}
