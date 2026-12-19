//Name: Rania Boateng Akoto |ID:22438775  |Question 4
public class PushNotification extends Notification {
     public PushNotification(String recipient, String message){
        super(recipient, message);
}


    @Override
    public String getChannel(){
        return "PUSH";
    }

     @Override
    public  boolean isValidRecipient(){
        String r = getRecipient();
        return r != null && r.startsWith("tok_") && r.length() >= 12;
    }

    @Override
public double getCost(){
    return 0.0;
}
}