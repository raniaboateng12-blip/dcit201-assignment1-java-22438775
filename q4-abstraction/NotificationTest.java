//Name: Rania Boateng Akoto |ID:22438775  |Question 4
public class NotificationTest {
      public static void main (String[] args){;
        NotificationService service = new NotificationService();

        String longMessage ="Reminder: End of Semester Examination starts on 25th December."
        + "Check Sakai for more information."
        +"Be at the assigned location 30min before time and remember to bring your Student ID."
        +"Learn the topics from the beginning of the semester to Riemman's sum.";

        service.add(new SmsNotification("0243448441", "Meeting scheduled to tomorrow."));
        service.add(new SmsNotification("0571075766", longMessage));
        service.add(new EmailNotification("rbakoto@ug.edu.gh", "Your login was Denied, Try again"));
        service.add(new PushNotification("tok_44587732", "Math 112 results have been uploaded, check Sakai"));
        service.add(new EmailNotification("not-an-email", "This email isn't important"));

        System.out.println("Sending all notifications:");
        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        System.out.println();
        System.out.println("Scheduling valid notifications:");
        service.scheduleAll("2026-12-01, 8:30");

}
}