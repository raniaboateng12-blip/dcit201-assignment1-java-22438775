# DCIT 201 -Assignment 1(Java)
**NAME:** Rania Boateng Akoto  
**Student ID:** 22438775

## Repository content

- `q1-encapsulation/` - Mobile money wallet class ( `MoMoWallet.java` ) and test file (`WalletTest.java`)

## How to run question 1
Open the terminal inside `q1-encapsulation` and run:

```bash
javac *.java
java WalletTest
```

## QUESTION 2: Inheritance.

### Class Hierarchy
```text
Vehicle
|__Trotro
 |__Taxi
  |__IntercityBus
   |__VipBus

### Overriding  `getRegistrationNumber() `in `Taxi`
```text
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber(){
                  ^
  overridden method is final
1 error
```

### Explanation.
`Vehicle` declares `getRegistrationNumber()`as `public final String getRegistrationNumber()`, so Java prevented the `Taxi` subclass from overriding it. Making the method `final` prevents the Vehicle's registration number from being redefined in subclasses, while letting subclasses read it via `super.getRegistrationNumber()` or `getRegistrationNumber.


## Question 3: Polymorphism.

For this question, I built a simple payroll system to show how inheritance, method overriding,overloading, and polymorphism work together.

### What's in `q3-polymorphism/`
-`Employee.java` -The parent class that stores each worker's name, staffId, and montly salary. It also has protected setters so the subclasses can update what they need without extra comstructors.
-`HourlyEmployee.java` - calculates pay using the hourly rate and hours worked.
-`CommissionEmployee.java` -Calulates pay from a base salary plus commission on total sales.
-`Intern.java` -Represents an intern receiving a fixed stipend.
-`Payroll.java`- Holds the helper methods: `totalPayroll` to sum up everyone's pay, two overloaded `calculateBonus` mrthods( one defaults to 10%, the other takes a custm percentage), and `describe` which uses `instanceof` to print a short summary dependingon the employee type.
-`PayrollTest.java` - The main file I used to put all four employee tyypes into one array and test the methods.

### How to run
Open a terminal in the `q3-polymorphism` folder and run:

```bash
javac *.java
java PayrollTest
```