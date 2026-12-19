# DCIT 201 -Assignment 1(Java)
**NAME:** Rania Boateng Akoto  
**Student ID:** 22438775
-**Repository:**https://github.com/raniaboateng12-blip/dcit201-assignment1-java-22438775 

## AI Usage Statement
I used AI assistant to help me know how to write in the README and explain some concepts.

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
## How to run
Open a terminal in the `q3-polymorphism` folder and run:

```bash
javac *.java
java VehicleTest
```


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

# Q4: Abstraction and Interfaces.

For this part, I built a small notification system to practice abstract classes, inferences and basic polymorphism.

`Notification` is the asbstract base class that holds the recipient and message, handles `send()`, and leaves `getChannel()`, `isValidRecipient()`, and `getCost()` for each channel to define.  `Schedulable` is a separate interface with `schedule(String dateTime)` so only channels that support scheduling have to implement it.

###Trying `new Notification(...)` in `main`
NotificationTest.java:3: error: Notification is abstract; cannot be instantiated
          Notification n = new Notification("02487754322", "test");
                            ^
1 error

### Explanation.

Java blocks that line because `Notification` ia an `abstract` class, so the compiler won't let you instantiate it directly. It acts as a shared blueprint for subclasses which have to supply the real behaviour of `getChannel()` , `isValidRecipient()`, and `getCost()` before an object can exist.

I used an abstract class for `Notification` because all notifications share the same state and core flow, while `Schedule` is an interface because scheduling is only an optional capacity.
## How to run
Open a terminal in the `q4-abstraction` folder and run:

```bash
javac *.java
java NotificationTest
```
