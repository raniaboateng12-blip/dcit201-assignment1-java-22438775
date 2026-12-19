//Name: Rania Boateng Akoto |ID:22438775  |Question 3
public class Intern extends Employee {
    private static final double stipend=1200.0;
    
    //constructor.
    public Intern(String name, String staffId){
        super(name, staffId);
        setMonthlySalary(stipend); 
      }

      //override.
      @Override
      public String getRole(){
        return "Intern";
      }
    }

