//Name: Rania Boateng Akoto |ID:22438775  |Question 2
// Trotro extends vehicle class.
    public class Trotro extends Vehicle{
        private String route;

        //super
        public Trotro(String registrationNumber, int capacity, double baseFare, String route){
            super(registrationNumber, capacity, baseFare);
            this.route= route;
        }
        //override
        @Override
        public double calculateFare(double km){
            return baseFare + 0.80 * km;
        }
        @Override 
        public String getDetails(){
            return super.getDetails() + " | Route: " + route;
        }
    }