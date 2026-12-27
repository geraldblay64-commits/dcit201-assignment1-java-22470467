# dcit201-assignment1-java--22470467-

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
[PASTE YOUR VehicleTest OUTPUT]
```

### Class hierarchy

```
[DRAW YOUR DIAGRAM]
```

### Compiler error when Taxi overrides getRegistrationNumber()

```
[PASTE THE ERROR FROM YOUR OWN TERMINAL]
```

[EXPLAIN IT IN YOUR OWN WORDS]

## AI use

I used AI (Gemini and Claude) to guide me through the work with the steps and help me correct README mistakes. Claude also arranged this README from my answers and output.