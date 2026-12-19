//Name: Rania Boateng Akoto |ID:22438775  |Question 4
public class EmailNotification extends Notification implements Schedulable {
      public EmailNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "EMAIL";
    }

    
    @Override
    public  boolean isValidRecipient(){
        String email = getRecipient();
        if(email==null){
            return false;
        }
        int at = email.indexOf('@');
        if (at == -1){
            return false;
        }
        int dot = email.indexOf('.',at);
        if (dot == -1){
            return false;
    }else{
        return true;
    }

}


@Override
public double getCost(){
    return 0.0;
}
@Override
 public String schedule(String dateTime){
        return "EMAIL scheduled for " + getRecipient()+ " at " + dateTime;
    }
}