# DCIT 201 Assignment 1 – Object-Oriented Programming Principles in Java

**Name:** Wumbei Ayman Saani Wumbei  
**Student ID:** 22467023

**GitHub Repository:**  
https://github.com/MrBumbles-Me/dcit201-assignment1-java-22467023

## Question 1: Encapsulation – Mobile Money Wallet

### Description

This program demonstrates encapsulation by using private fields and public methods to control access to wallet information and operations.

### Files

- MoMoWallet.java
- WalletTest.java

### How to Run

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Sample Output

```text
VALID DEPOSIT: true
INVALID DEPOSIT: false
WRONG PIN WITHDRAWAL: false
SUCCESSFUL WITHDRAWAL: true
SUCCESSFUL TRANSFER: true
WITHDRAWAL ABOVE BALANCE: false
WITHDRAWAL ABOVE DAILY LIMIT: false
CHANGE PIN: true
INVALID PHONE CAUGHT: Invalid phone number

FINAL WALLETS:
Ama Mensah (024****567): GHS 4500.00
Kwame Asare (055****543): GHS 500.00
Wallet 1 Transactions: 3
Wallet 2 Transactions: 1
```

### Questions and Answers

**1. Why is there no setBalance() or setPin() method?**

There is no setBalance() method because the balance should only change through valid wallet operations such as deposits, withdrawals and transfers. There is no general setPin() method because the PIN should only be changed through the changePin() method, which checks the old PIN first.

**2. What are the risks of making the balance public?**

Making the balance public would allow anyone to change it directly without following the wallet rules. This could lead to incorrect balances and unauthorized transactions.

---

## Question 2: Inheritance – Transport Fares

### Description

This program demonstrates inheritance using a Vehicle superclass and different subclasses: Trotro, Taxi, IntercityBus and VipBus.

### Files

- Vehicle.java
- Trotro.java
- Taxi.java
- IntercityBus.java
- VipBus.java
- VehicleTest.java

### How to Run

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Sample Output

```text
Registration Number: GR-1234-25, Capacity: 40, Base Fare: GHS 10.0
Fare for 20 km: GHS 40.0
--------------------------------
Registration Number: GR-5678-25, Capacity: 18, Base Fare: GHS 5.0, Route: Madina to Circle
Fare for 20 km: GHS 21.0
--------------------------------
Registration Number: GR-9012-25, Capacity: 4, Base Fare: GHS 15.0, Air Conditioned: true
Fare for 20 km: GHS 54.0
--------------------------------
Registration Number: GR-3456-25, Capacity: 50, Base Fare: GHS 20.0, Company: VIP Jeoun
Fare for 20 km: GHS 50.0
--------------------------------
Registration Number: GR-7890-25, Capacity: 45, Base Fare: GHS 30.0, Company: STC, Wi-Fi: true
Fare for 20 km: GHS 90.0
--------------------------------
```

### Questions and Answers

**1. Explain the class hierarchy.**

Vehicle is the superclass. Trotro, Taxi and IntercityBus inherit directly from Vehicle. VipBus inherits from IntercityBus, making IntercityBus its parent class.

**2. What happens if getRegistrationNumber() is overridden in Taxi?**

The compiler produces an error because getRegistrationNumber() is declared final in Vehicle. A final method cannot be overridden by a subclass.

The error indicates that getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle because the overridden method is final.

---

## Question 3: Polymorphism – Staff Payroll

### Description

This program demonstrates polymorphism using Employee, HourlyEmployee, CommissionEmployee and Intern classes.

### Files

- Employee.java
- HourlyEmployee.java
- CommissionEmployee.java
- Intern.java
- Payroll.java
- PayrollTest.java

### How to Run

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Sample Output

```text
EMPLOYEE PAYROLL
Staff ID: E001, Name: John Mensah, Role: Salaried, Pay: GHS 3000.0
Fixed Monthly Pay: GHS 3000.0
-----------------------------
Staff ID: E002, Name: Ama Boateng, Role: Hourly, Pay: GHS 3800.0
Hours Worked: 180.0
-----------------------------
Staff ID: E003, Name: Kwame Asare, Role: Commission, Pay: GHS 2500.0
Sales Total: 10000.0
-----------------------------
Staff ID: E004, Name: Akosua Mensimah, Role: Intern, Pay: GHS 1200.0
Fixed Monthly Pay: GHS 1200.0
-----------------------------
TOTAL PAYROLL: GHS 10500.0
10% BONUS: GHS 300.0
15% BONUS: GHS 450.0
```

### Questions and Answers

**1. Identify compile-time and runtime polymorphism.**

Compile-time polymorphism is demonstrated through method overloading in the calculateBonus() methods. Runtime polymorphism is demonstrated through method overriding in the different employee subclasses.

**2. How does the program display the correct role when using an Employee array?**

Each object overrides the getRole() method. Java determines the actual object type at runtime and calls the appropriate overridden method.

---

## Question 4: Abstraction – Student Notification Service

### Description

This program demonstrates abstraction using an abstract Notification class and a Schedulable interface. It supports SMS, Email and Push notifications.

### Files

- Notification.java
- Schedulable.java
- SmsNotification.java
- EmailNotification.java
- PushNotification.java
- NotificationService.java
- NotificationTest.java

### How to Run

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Sample Output

```text
SENDING NOTIFICATIONS
Channel: SMS, Recipient: 0241234567, Message: Your payment has been received..., Cost: GHS 0.05
Channel: SMS, Recipient: 0559876543, Message: This is a long SMS message tha..., Cost: GHS 0.1
Channel: Email, Recipient: ama@gmail.com, Message: Welcome to our notification se..., Cost: GHS 0.0
Channel: Push Notification, Recipient: tok_123456789, Message: You have a new notification., Cost: GHS 0.0
Notification failed: Invalid recipient

TOTAL COST: GHS 0.15000000000000002

SCHEDULING NOTIFICATIONS
SMS scheduled for 2026-12-28 10:00
SMS scheduled for 2026-12-28 10:00
Email scheduled for 2026-12-28 10:00
```

### Questions and Answers

**1. What happens when you try to instantiate the abstract Notification class?**

The compiler produces an error because an abstract class cannot be instantiated directly.

The error message is:

```text
Notification is abstract; cannot be instantiated
```

**2. Explain the difference between an abstract class and an interface.**

An abstract class can contain fields, constructors and both abstract and implemented methods. An interface defines methods that classes agree to implement. A class can extend only one class but can implement multiple interfaces.

---

## AI Usage Declaration

AI tools (Claud AI) were used for explanations only during the development of this assignment. I reviewed, tested and worked through the programs to understand how they function.
