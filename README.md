# DCIT 201 Assignment 1 (Java)

Name: Gerald Blay Ebo

Student ID: 22470467

Repository: https://github.com/geraldblay64-commits/dcit201-assignment1-java-22470467

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
[PASTE THE FIRST LINES OF YOUR OUTPUT HERE]
Withdraw valid (1000): true
Transfer Ama -> Kwame (2500): true
Withdraw > balance (99999): false
Withdraw > daily limit (2000): false
Change PIN (1234 -> 9876): true
Withdraw with new PIN (500): true
Caught invalid phone number: Phone number must be 10 digits starting with 0.

--- Final Wallets ---
Ama Mensah (024****567): GHS 2000.00 | Transactions: 4
Kwame Boateng (020****567): GHS 2500.00 | Transactions: 1
```

### Why there is no setBalance()

Methods like withdraw() can enforce some rules like checking if you actually have money in the account before letting you take it out.

### Why the class has no getPin()

The pin shows who you are. If any part of the program has access to the wallet, it could just read the PIN and use it to approve withdrawals or transfers on its own.

### What could go wrong if balance was public

Someone could withdraw money directly from the balance without ever entering a PIN or respecting the limit. Someone could also change it to a fake or negative amount.

## Question 2: Inheritance

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
[Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | 20km Fare: GHS 21.00
Reg: GW-4410-23 | Capacity: 4 | A/C: Yes | 20km Fare: GHS 48.00
Reg: GT-8821-25 | Capacity: 45 | Company: STC | 20km Fare: GHS 60.00
Reg: GE-9002-26 | Capacity: 36 | Company: VIP Jeoun | Wi-Fi: Yes | 20km Fare: GHS 105.00]
```

### Class hierarchy

```
[DRAW YOUR DIAGRAM]
```

### Compiler error when Taxi overrides getRegistrationNumber()

```
[Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error]
```

### question 3 Polymorphism
# Department Payroll System

Java payroll demo using one `Employee[]` loop for salaried, hourly, commission, and intern staff.

## Polymorphism
- **Compile-time:** Overloaded `Payroll.calculateBonus` methods—Java picks which one to run from the arguments you pass.
- **Run-time:** Overridden `calculatePay()`, `getRole()`, and `toString()`. Because `Employee.toString()` calls `getRole()` and `calculatePay()`, subclasses plug in their own values automatically.

## Why `Employee[]` prints the right role
The array type just sets the compile-time ceiling; each slot still holds a real subclass object on the heap. At run time, `println` -> `toString()` -> `getRole()` dispatches to that object's override (`"Intern"`, `"Hourly"`, `"Commission"`, or `"Salaried"`).

### question 4 Abstraction
# Faculty Notification System

Sends SMS, email, and push alerts through a single `NotificationService` that only knows about `Notification` and `Schedulable`.

## Trying `new Notification(...)`

If you add `Notification n = new Notification("test", "hello");` inside `main`, `javac` fails with:

```text
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("test", "hello");
                         ^
1 error

## AI use

I used AI (Gemini and Claude) to guide me through the work with the steps and help me correct README mistakes. Claude also arranged this README from my answers and output.