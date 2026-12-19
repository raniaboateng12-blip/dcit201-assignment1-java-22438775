//Name: Rania Boateng Akoto |ID:22438775  |Question 4
import java.util.ArrayList;
import java.util.List;
public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification){
        notifications.add(notification);
    }

    public double sendAll(){
        double totalCost=0.0;

        for(Notification item : notifications){
            String output = item.send();
            System.out.println(output);

            if(item.isValidRecipient()){
                totalCost += item.getCost();
            }
         }
         return totalCost;
        }

    public void scheduleAll(String dateTime){
      for(Notification item : notifications){
        if(item.isValidRecipient() && item instanceof Schedulable){
            Schedulable schedulable= (Schedulable)item;
            System.out.println(schedulable.schedule(dateTime));
        }
      }
    }  
    }

