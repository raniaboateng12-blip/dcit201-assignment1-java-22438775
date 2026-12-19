//Name: Rania Boateng Akoto |ID:22438775  |Question 2
public class PayrollTest {
       public static void main (String[] args){
        Employee Salaried = new Employee("Akosua Boateng","442261");
        Salaried.setMonthlySalary(8500);

        Employee[] staff={
            Salaried,
            new HourlyEmployee("Isaac Kumi", "882143", 25, 160),
            new CommissionEmployee("Frank Acheampong", "664293", 3000.00, 8000.00, 0.6),
            new Intern("Faustina Ebo", "993321") 
        };

        System.out.println("===Staff Payroll===");
        for (Employee person : staff){
            System.out.println(person);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n=== Bonus Checks===");
        System.out.printf("Default(10%%): GHS %.2f%n", Payroll.calculateBonus(Salaried));
        System.out.printf("Custom(18%%): GHS %.2f%n", Payroll.calculateBonus(Salaried, 18.0));

        System.out.println("===Describe===");
        for (Employee person: staff){
            System.out.println(Payroll.describe(person));
        }

}
}