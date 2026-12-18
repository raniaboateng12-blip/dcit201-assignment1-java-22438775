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