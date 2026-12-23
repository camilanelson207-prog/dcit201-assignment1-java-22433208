// Camila Awurakua Nelson
// 22433298
// Question 4: Abstraction

public class PushNotification extends Notification{

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }
    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();

        if(token == null) {
            return false;
        }
        if(!token.startsWith("tok_")) {
            return false;
        }
        if (token.length() < 12) {
            return false;
        }
        return true;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
