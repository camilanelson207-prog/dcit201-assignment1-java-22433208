// Camila Awurakua Nelson
// 22433208
// Question 4: Abstraction
public class NotificationTest {
    public static void main(String[] args){
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0554332012","Find your attatched exam timetable"));

        service.add(new SmsNotification("0245559781", "Dear student, we wish to inform you that due o the construction"
        + "happening at the volta road, students are adviced to not pass that route."
        + "Additionally, the route leading to that road will also be blocked."));

        service.add(new SmsNotification("05578", "The number is too short."));

        service.add(new EmailNotification("jhusticemensah05@st.ug.edu.gh", "Pending assignment for DCIT 203"));
        service.add(new EmailNotification("dquansah211.st.ug.edu.gh", "There is no @ in this address."));

        service.add(new PushNotification("token_9f3euhd753d23", "UGEL Water is being shared at Jean Nelson" ));
        service.add(new PushNotification("tok_h630dbj39", "Token is short"));

        double total = service.sendALL();
        System.out.println();
        System.out.println("Total cost:  GHS " + total);

        service.scheduleAll("2026-12-23 09:00");


    }
}
