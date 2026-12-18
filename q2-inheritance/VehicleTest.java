//Name: Rania Boateng Akoto |ID:22438775  |Question 2
public class VehicleTest {
     public static void main (String[] args){
        Vehicle[] vehicles = {
            new Trotro("GW-2222-20", 23, 15, "Atomic-Amasaman"),
            new Taxi("GR-2222-20", 20,true),
            new IntercityBus("GE-2222-20", 60, 200, "STC"),
            new VipBus("GR-2222-20", 40, 150, "Yu Tong", true)
        };
        double km = 20.0;

        for(Vehicle v : vehicles){
            System.out.println(v.getDetails());
            System.out.println("Fare for " + km + "km: GHS " + v.calculateFare(km));
            System.out.println();
        }
}
}
