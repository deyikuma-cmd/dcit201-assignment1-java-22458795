# DCIT 201: PROGRAMMING I
## ASSIGNMENT 1: OBJECT-ORIENTED PROGRAMMING PRINCIPLES IN JAVA

**University:** University of Ghana  
**Department:** Computer Science  
**Academic Year:** First Semester, 2026/2027  
**Student Name:** Deana Eyram Kuma  
**Student ID:** 22458795  
**GitHub Repository:** [https://github.com/deyikuma-cmd/dcit201-assignment1-java-22458795]

---

# PROJECT OVERVIEW

This assignment demonstrates the four principles of Object-Oriented Programming (OOP) in Java:

1. Encapsulation: Mobile Money Wallet
2. Inheritance: Transport Fares
3. Polymorphism: Staff Payroll
4. Abstraction: Student Notification Service

Each question is implemented in a separate folder.

The project was developed using Java and IntelliJ IDEA with JDK 27.

---

# PROJECT STRUCTURE

```text
dcit201-assignment1-java-22458795/
|
|-- README.md
|-- .gitignore
|
|-- q1-encapsulation/
|   |-- MoMoWallet.java
|   |-- WalletTest.java
|
|-- q2-inheritance/
|   |-- Vehicle.java
|   |-- Trotro.java
|   |-- Taxi.java
|   |-- IntercityBus.java
|   |-- VipBus.java
|   |-- VehicleTest.java
|
|-- q3-polymorphism/
|   |-- Employee.java
|   |-- HourlyEmployee.java
|   |-- CommissionEmployee.java
|   |-- Intern.java
|   |-- Payroll.java
|   |-- PayrollTest.java
|
|-- q4-abstraction/
    |-- Notification.java
    |-- Schedulable.java
    |-- SmsNotification.java
    |-- EmailNotification.java
    |-- PushNotification.java
    |-- NotificationService.java
    |-- NotificationTest.java
```

---

# QUESTION 1: ENCAPSULATION

## Mobile Money Wallet

This question demonstrates encapsulation by protecting the wallet's balance and PIN using private fields.

The MoMoWallet class provides methods for:

- Depositing money
- Withdrawing money
- Transferring money
- Changing the PIN
- Checking wallet information
- Enforcing a daily withdrawal limit

## How to Run

Open a terminal inside the q1-encapsulation folder.

Compile:

```bash
javac *.java
```

Run:

```bash
java Wall*tTest
```

## Sample Output

The f*llowing is illustrative output bas*d on the test program.
*eplace it with the exact output fr*m your own successful run.

```tex*
1. Valid deposit:
true

2. Invali* deposit:
false

3. Withdrawal wit* wrong PIN:
false

4. Successful w*thdrawal:
true

5. Transfer betwee* wallets:
true

6. Withdrawal larg*r than balance:
false

7. Withdraw*l exceeding daily limit:
false

8.*Change PIN:
true

9. Invalid phone*number:
Error caught: Invalid phon* number

10. Final wallet details:*Ama Mensah (024****567): GHS 4500.*0
Kofi Asante (055****543): GHS 15*0.00

11. Transaction counts:
Wall*t 1 transactions: 3
Wallet 2 trans*ctions: 1
```

## Why is there no *etBalance() method?

The MoMoWalle* class does not have a setBalance(* method because the balance should*only change through valid transact*ons.

Allowing other classes to ch*nge the balance directly would byp*ss important checks*such as sufficient funds and withd*awal limits.

## Why is there no g*tPin() method?

The PIN is private*information used*to authorize transactions.

Provid*ng a getPin() method would allow o*her classes to retrieve the PIN, c*eating a security risk.

Instead, *he wallet verifies the PIN interna*ly.

## What could go wrong if bal*nce were public?

If balance were *ublic, another class could change *t directly.

For example, someone *ould increase the balance without *aking a deposit or reduce it witho*t providing the correct PIN.

This*would make the wallet unreliable*and insecure.

---

# QUESTION 2: *NHERITANCE

## Transport Fares

Th*s question demonstrates inheritanc* using a parent Vehicle class and *everal subclasses.

The subclasses*inherit common properties and meth*ds from Vehicle.

## Class Hierarc*y

```text
Vehicle
|
|-- Trotro
*
|-- Taxi
|
|-- IntercityBus
     *|
      |-- VipBus
```

## How to *un

Open a terminal inside the q2-*nheritance folder.

Compile:

```b*sh
javac *.java
```

Run:

```bash*java VehicleTest
```

## Sample Ou*put

Replace this illustrative out*ut with your actual console output*

```text
Reg: GR*1234-24 | Capacity: 15
Fare for 20*km: GHS 40.00
--------------------*--------
Reg: GT-4567*25 | Capacity: 18 | Route: Madina *o Circle
Fare for 20 km: GHS 21.00*-----------------------------
Reg:*GE-7890-24 | Capacity: 4 | A/C: Ye**Fare for 20 km: GHS 54.00
--------*--------------------
*eg: AS-2345-25 | Capacity: 45 | Co*pany: STC
Fare for 20 km: GHS 50.0*
-----------------------------
Reg* GW-6789-25 | Capacity: 50 |*Company: VIP Jeoun | Wi-Fi: Yes
Fa*e for 20 km: GHS 90.00
-----------*-----------------
```

## Why can'* Taxi override getRegistrationNumb*r()?

The getRegistrationNumber() *ethod is declared final in the Veh*cle class.

In Java, a final metho* cannot be overridden by a subclas*.

This ensures that subclasses ca*not change how the registration nu*ber is retrieved.

## Compiler Err*r Experiment

To test this, tempor*rily add the following method insi*e Taxi.java:

```java
@Override
pu*lic String getRegistrationNumber()*{
    return "TEST";
}
```

Compil* the code and copy the exact compi*er error below.

```text
[PASTE YOUR ACTUAL COMPILER ERROR HERE]
```
*This error occurs because getRegis*rationNumber() is a final method i* Vehicle.

Remove the temporary me*hod afterward so the project compi*es successfully.

---

# QUESTION *: POLYMORPHISM

## Staff Payroll

*his question demonstrates polymorp*ism by calculating salaries for di*ferent types of employees.

The em*loyee types include:

- Salaried e*ployees
- Hourly employees
- Commi*sion employees
- Interns

All empl*yees are stored in a single Employ*e array.

## How to Run

Open a te*minal inside the q3-polymorphism f*lder.

Compile:

```bash
javac *.j*va
```

Run:

```bash
java Payroll*est
```

## Sample Output

Replace*this illustrative output with your*actual console output.

```text
==* STAFF PAYROLL ===
EMP001 | Ama*Mensah | Salaried | GHS 3500.00
EM*002 | Kofi Asante | Hourly | GHS 3*00.00
EMP003 | Akosua Boateng | Co*mission | GHS 3000.00
EMP004 | Yaw*Owusu | Intern | GHS 1200.00

=== *OTAL PAYROLL ===
Total Payroll: GH* 11200.00

=== BONUS CALCULATIONS *==
Default 10% Bonus: GHS 350.00
1*