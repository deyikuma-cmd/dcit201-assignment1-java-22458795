# UNIVERSITY OF GHANA
# DEPARTMENT OF COMPUTER SCIENCE
# DCIT 201: PROGRAMMING I

# ASSIGNMENT 1
# OBJECT-ORIENTED PROGRAMMING PRINCIPLES IN JAVA

Academic Year: First Semester, 2026/2027
Full Name: Deana Eyram Kuma
Student ID: 22458795
GitHub Repository: https://github.com/deyikuma-cmd/dcit201-assignment1-java-22458795

--------------------------------------------------

# PROJECT OVERVIEW

This assignment demonstrates the four main principles of
Object-Oriented Programming in Java.

The four principles are:

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

Each question is implemented in a separate folder.

The project was developed using Java, JDK 27,
and IntelliJ IDEA.

--------------------------------------------------

# PROJECT STRUCTURE

```text
dcit201-assignment1-java-22458795/
│
├── README.md
├── .gitignore
│
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
│
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
│
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
│
└── q4-abstraction/
    ├── Notification.java
    ├── Schedulable.java
    ├── SmsNotification.java
    ├── EmailNotification.java
    ├── PushNotification.java
    ├── NotificationService.java
    └── NotificationTest.java
```

--------------------------------------------------

# QUESTION 1: ENCAPSULATION

# MOBILE MONEY WALLET

This question demonstrates encapsulation using a
mobile money wallet system.

The MoMoWallet class protects sensitive information
such as the balance and PIN by declaring them private.

The class provides methods for depositing money,
withdrawing money, transferring money, and changing
the PIN.

It also enforces a daily withdrawal limit of GHS 5,000.

# HOW TO RUN QUESTION 1

Open the terminal inside the q1-encapsulation folder.

Compile the Java files:

javac *.java

Run the test program:

java WalletTest

# QUESTION 1 SAMPLE OUTPUT

This is sample output based on the test program.
Replace it with your actual console output.

1. Valid deposit:
   true

2. Invalid deposit:
   false

3. Withdrawal with wrong PIN:
   false

4. Successful withdrawal:
   true

5. Transfer between wallets:
   true

6. Withdrawal larger than balance:
   false

7. Withdrawal exceeding daily limit:
   false

8. Change PIN:
   true

9. Invalid phone number:
   Error caught: Invalid phone number

10. Final wallet details:
    Ama Mensah (024 [four hidden digits] 567): GHS 4500.00
    Kofi Asante (055 [four hidden digits] 543): GHS 1500.00

11. Transaction counts:
    Wallet 1 transactions: 3
    Wallet 2 transactions: 1

Note: The actual masked phone numbers use four asterisk
characters in place of the four hidden digits.
Copy the exact output from IntelliJ before submission.

# WHY IS THERE NO setBalance() METHOD?

The MoMoWallet class does not have a setBalance()
method because the balance should only be changed
through valid transactions.

Allowing direct changes to the balance would bypass
important checks such as sufficient funds and
withdrawal limits.

# WHY IS THERE NO getPin() METHOD?

The PIN is private information used to authorize
transactions.

Providing a getPin() method would allow other
classes to retrieve the PIN, creating a security risk.

Instead, the wallet verifies the PIN internally.

# WHAT COULD GO WRONG IF BALANCE WERE PUBLIC?

If balance were public, another class could
change it directly.

For example, someone could increase the balance
without making a deposit or reduce it without
providing the correct PIN.

This would make the wallet unreliable and insecure.

--------------------------------------------------

# QUESTION 2: INHERITANCE

# TRANSPORT FARES

This question demonstrates inheritance using
a parent Vehicle class and several subclasses.

The subclasses inherit common properties and
methods from Vehicle.

# CLASS HIERARCHY

Vehicle
|
|-- Trotro
|
|-- Taxi
|
|-- IntercityBus
|
|-- VipBus

# HOW TO RUN QUESTION 2

Open the terminal inside the q2-inheritance folder.

Compile:

javac *.java

Run:

java VehicleTest

# QUESTION 2 SAMPLE OUTPUT

Replace this sample with your actual console output.

Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 40.00
-----------------------------
Reg: GT-4567-25 | Capacity: 18 | Route: Madina to Circle
Fare for 20 km: GHS 21.00
-----------------------------
Reg: GE-7890-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 54.00
-----------------------------
Reg: AS-2345-25 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
-----------------------------
Reg: GW-6789-25 | Capacity: 50 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
-----------------------------

# WHY CAN'T TAXI OVERRIDE getRegistrationNumber()?

The getRegistrationNumber() method is declared
final in the Vehicle class.

In Java, a final method cannot be overridden
by a subclass.

This ensures that subclasses cannot change
how the registration number is retrieved.

# COMPILER ERROR EXPERIMENT

To test this, temporarily add the following
method inside Taxi.java:

@Override
public String getRegistrationNumber() {
return "TEST";
}

Compile the program.

Paste the exact compiler error below:

PASTE YOUR ACTUAL COMPILER ERROR HERE

The error occurs because getRegistrationNumber()
is a final method in Vehicle.

Remove the temporary method after recording
the error.

--------------------------------------------------

# QUESTION 3: POLYMORPHISM

# STAFF PAYROLL

This question demonstrates polymorphism by
calculating salaries for different types of employees.

The employee types include:

- Salaried employees
- Hourly employees
- Commission employees
- Interns

All employees are stored in a single Employee array.

# HOW TO RUN QUESTION 3

Open the terminal inside the q3-polymorphism folder.

Compile:

javac *.java

Run:

java PayrollTest

# QUESTION 3 SAMPLE OUTPUT

Replace this sample with your actual console output.

=== STAFF PAYROLL ===
EMP001 | Ama Mensah | Salaried | GHS 3500.00
EMP002 | Kofi Asante | Hourly | GHS 3500.00
EMP003 | Akosua Boateng | Commission | GHS 3000.00
EMP004 | Yaw Owusu | Intern | GHS 1200.00

=== TOTAL PAYROLL ===
Total Payroll: GHS 11200.00

=== BONUS CALCULATIONS ===
Default 10% Bonus: GHS 350.00
15% Bonus: GHS 525.00

=== EMPLOYEE DESCRIPTIONS ===
Ama Mensah is on a fixed amount.
Kofi Asante worked 170.0 hours.
Akosua Boateng made sales of GHS 10000.0
Yaw Owusu is on a fixed amount.

# COMPILE-TIME POLYMORPHISM

Compile-time polymorphism is demonstrated
through method overloading in Payroll.java.

The calculateBonus() method has two versions:

calculateBonus(Employee e)

calculateBonus(Employee e, double percent)

The first calculates a default 10% bonus.

The second calculates a bonus using a
specified percentage.

Java determines which method to call based
on the arguments supplied.

# RUN-TIME POLYMORPHISM

Run-time polymorphism is demonstrated
through method overriding.

Different employee subclasses override
methods such as calculatePay() and getRole().

Java selects the appropriate implementation
based on the actual employee object.

# WHY DOES EACH EMPLOYEE PRINT THE CORRECT ROLE?

Although the employees are stored in an
Employee array, each object retains its
actual class type.

The toString() method calls getRole()
and calculatePay().

Because these methods can be overridden,
Java calls the appropriate subclass
implementation at run time.

This allows hourly employees, commission
employees, and interns to display their
correct roles and salaries.

--------------------------------------------------

# QUESTION 4: ABSTRACTION

# STUDENT NOTIFICATION SERVICE

This question demonstrates abstraction using
an abstract Notification class and a
Schedulable interface.

The system supports three notification channels:

- SMS
- Email
- Push notifications

Each notification type implements its own
recipient validation and cost calculation.

# HOW TO RUN QUESTION 4

Open the terminal inside the q4-abstraction folder.

Compile:

javac *.java

Run:

java NotificationTest

# QUESTION 4 SAMPLE OUTPUT

Replace this sample with your actual console output.

=== SENDING NOTIFICATIONS ===
SMS to 0241234567: Your lecture starts at 9 AM to... | Cost: GHS 0.05
Email to student@ug.edu.gh: Please check your student port... | Cost: GHS 0.00
Push to tok_123456789: You have a new notification. | Cost: GHS 0.00
Failed: Invalid recipient 12345
SMS to 0559876543: Important faculty announcement... | Cost: GHS 0.10

=== TOTAL COST ===
Total notification cost: GHS 0.15

=== SCHEDULING NOTIFICATIONS ===
SMS scheduled for 0241234567 at 2027-01-15 10:00
Email scheduled for student@ug.edu.gh at 2027-01-15 10:00
SMS scheduled for 0559876543 at 2027-01-15 10:00

# WHY CAN'T NOTIFICATION BE INSTANTIATED DIRECTLY?

Notification is declared as an abstract class.

An abstract class cannot be instantiated
directly because it may contain abstract
methods without implementations.

The Notification class declares the methods
getChannel(), isValidRecipient(), and getCost().

Concrete subclasses must implement these methods.

# COMPILER ERROR EXPERIMENT

To demonstrate this, temporarily place
the following statement inside a main() method:

Notification notification =
new Notification("0241234567", "Hello");

Compile the program.

Paste the exact compiler error below:

PASTE YOUR ACTUAL COMPILER ERROR HERE

The error occurs because Notification
is an abstract class.

Remove the temporary statement after
recording the error.

# WHY USE THE SCHEDULABLE INTERFACE?

The Schedulable interface defines a
scheduling capability.

SmsNotification and EmailNotification
implement this interface because they
support scheduling.

PushNotification does not implement Schedulable.

This allows NotificationService to schedule
only valid notifications that support scheduling.

--------------------------------------------------

# AI TOOL USAGE

I used Microsoft Copilot to assist
with this assignment.

Copilot helped me:

- Understand object-oriented programming concepts.
- Draft Java classes and test programs.
- Understand Java syntax and methods.
- Troubleshoot IntelliJ IDEA and GitHub issues.
- Prepare explanations and documentation.

I am responsible for reviewing, understanding,
compiling, testing, and correcting the code
submitted for this assignment.

--------------------------------------------------

# SUBMISSION CHECKLIST

1. All four question folders are present.
2. All 21 Java files are in their correct folders.
3. Every Java file contains my name, student ID, and question number.
4. All four test programs compile and run successfully.
5. Actual outputs have replaced the sample outputs.
6. Required compiler errors have been recorded.
7. The public GitHub repository link has been added.
8. The repository contains at least five commits.
9. The .gitignore file contains the required class-file pattern.
10. The repository is publicly accessible.
11. The GitHub ZIP contains README.md and all four question folders.
12. The ZIP file has been uploaded to Sakai.

--------------------------------------------------

# END OF ASSIGNMENT