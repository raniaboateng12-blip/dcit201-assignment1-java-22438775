//Name: Rania Boateng Akoto |ID:22438775  |Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "SMS";
    }

    @Override
    public  boolean isValidRecipient(){
        String r = getRecipient();
        if(r==null || !r.matches("0\\d{9}")){
            return false;
        }
        return true;
    }

    @Override
    public double getCost(){
        int length= getMessage().length();
       int blocks = (int) Math.ceil(length/160.0);
       return Math.max(1, blocks)*0.05;
    }
    @Override 
    public String schedule(String dateTime){
        return "SMS scheduled for " + getRecipient()+ " at " + dateTime;
    }
}
