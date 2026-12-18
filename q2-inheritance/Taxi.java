//Name: Rania Boateng Akoto |ID:22438775  |Question 2
//Taxi extends Vehicle class.
    public class Taxi extends Vehicle{
        private boolean airConditioned;

        public Taxi(String reg, double baseFare, boolean airConditioned){
            super(reg, 4, baseFare);
            this.airConditioned =airConditioned;
        }
         @Override
        public double calculateFare(double km){
           double fare = super.calculateFare(km);
           if (airConditioned){
            fare = fare+ (0.20*fare);
           }
           return fare;
        }

    @Override
    public String getDetails(){
      if (airConditioned){
        return super.getDetails() + " | A/C: Yes";
      }else {
        return super.getDetails() + " | A/C: No";
      } 
    }
}
