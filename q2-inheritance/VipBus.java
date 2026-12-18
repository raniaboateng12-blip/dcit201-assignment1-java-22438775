//Name: Rania Boateng Akoto |ID:22438775  |Question 2
//VipBus extends IntercityBus class
public class VipBus extends IntercityBus{
  private boolean Wifi;

public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean Wifi){
 super(registrationNumber, capacity, baseFare, company);
      this.Wifi = Wifi;   
    }

     public boolean Wifi(){
        return Wifi;
}

 @Override
    public String getDetails(){
        if(Wifi){
        return super.getDetails() +" | WI-FI: Yes";
        }else{
        return super.getDetails() +" | WI-FI: No";
        }
}

@Override
public double calculateFare(double km){
    return 1.5*super.calculateFare(km);
}
}
