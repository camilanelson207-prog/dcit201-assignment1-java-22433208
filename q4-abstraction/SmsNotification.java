// Camila Awurakua Nelson
// 22433208
// Question 4: Abstraction
public class SmsNotification extends Notification implements  Schedulable {

    public SmsNotification( String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String number = getRecipient();
        return  number != null && number.matches("0\\d{9}");
    }
    @Override
    public double getCost() {
        int length = getMessage().length();
        int segments = length / 160;
        if (length % 160 !=0){
            segments++;
        }
        return segments * 0.05;
    }
    @Override
    public String schedule(String dateTime){
        return  "SMS to " + getRecipient() + " schedule for " + dateTime;
    }
}
