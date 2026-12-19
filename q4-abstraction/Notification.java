//Name: Rania Boateng Akoto |ID:22438775  |Question 4
public abstract class Notification {
    private final String recipient;
    private final String message;
    
    //constructor
    public Notification(String recipient, String message){
        this.recipient= recipient;
        this.message =message;
    }

    //Getters.
    public String getRecipient(){
        return recipient;
    }
    public String getMessage(){
        return message;
    }
    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    //Public final String send.
    public final String send(){
        if(!isValidRecipient()){
            return "FAILED [" + getChannel() + "] Invalid recipient: "+ recipient;
        }else{

             String preview= message.length()> 30
            ? message.substring(0, 30)+ "..."
            :message;

            return String.format(
                "SENT [%s] to %s: %s |Cost: GHS %.2f",
                getChannel(),
                recipient,
                preview,
                getCost()
            );       
        }
        }
    }
        