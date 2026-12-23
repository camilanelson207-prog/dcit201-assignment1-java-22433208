// Camila Awurakua Nelson
// 22433208
// Question 4: Abstraction
public class EmailNotification extends Notification implements Schedulable{

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();

        if(address == null) {
            return false;
        }
        if(!address.contains("@")) {
            return false;
        }

        int at = address.indexOf('@');
        String afterAT = address.substring(at + 1);

        if(afterAT.contains(".")){
            return true;
        } else {
            return false;
        }
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public  String schedule(String dateTime){
        return  " Email to " + getRecipient() + " schedule for " + dateTime;
    }
}
