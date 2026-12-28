# DCIT 201 – Assignment 1: Java OOP

**Full Name:** Mawulawoe Kodjo Kulekpo
**Student ID:** 22486702

**Public Repository:** [https://github.com/Mckule33/dcit201-assignment1-java-22486702](https://github.com/Mckule33/dcit201-assignment1-java-22486702)

---

## Question 1: Encapsulation – Mobile Money Wallet

### How to Run

1. Open the `q1-encapsulation` folder in the terminal.
2. Compile the Java files:

```bash
javac *.java
```

3. Run the test program:

```bash
java WalletTest
```

### Program Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN change: true
Invalid phone caught: Invalid phone number.

Final wallet details:
Bernard (024****454): GHS 4500.00
Martha (054****041): GHS 1000.00
```

### In Your README

**1. Why does the class have no setBalance() and no getPin()?**

The class has no `setBalance()` because the balance should not be changed directly from outside the class. All balance changes must happen through controlled methods such as `deposit()`, `withdraw()` and `transfer()`. It has no `getPin()` because the PIN is confidential and should not be accessible from outside the class.

**2. What could go wrong if balance were public?**

If balance were public, anyone using the class could directly change it without making a deposit or completing an authorised withdrawal. This could lead to unauthorised transactions, incorrect balances and security problems.

---


Question 2: Inheritance – Transport Fares

### Class Hierarchy

- **Vehicle** (Parent Class)
  - **Trotro**
  - **Taxi**
  - **IntercityBus**
    - **VipBus** (inherits from IntercityBus)

How to Run

Open the q2-inheritance folder in the terminal.

Compile the Java files:

javac *.java

Run the test program:

java VehicleTest

Program Output

Reg: GR-9070-24 | Capacity: 15 | Route: Accra-Kasoa
Fare for 20 km: GHS 26.00

Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 60.00

Reg: GW-9012-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 70.00

Reg: GV-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 135.00

In Your README

1. Why can Taxi not override getRegistrationNumber()?

The getRegistrationNumber() method is declared as final in the Vehicle class. Java does not allow a final method to be overridden by a subclass. This ensures that the original implementation is preserved.

2. Compiler Error

When I temporarily attempted to override the method in Taxi, the compiler produced this error:

Taxi.java:34: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error

This confirms that Java prevents subclasses from overriding methods declared as final in their parent class.


## Question 3: Polymorphism – Staff Payroll

### How to Run

1. Open the `q3-polymorphism` folder in the terminal.
2. Compile the Java files:

```bash
javac *.java
```

3. Run the test program:

```bash
java PayrollTest
```

### Program Output

```text
EMPLOYEE PAYROLL
Staff ID: ST001 | Name: Martha | Role: Salaried | Pay: GHS 3500.00
Staff ID: ST002 | Name: Kofi | Role: Hourly | Pay: GHS 3500.00
Staff ID: ST003 | Name: Owusua | Role: Commission | Pay: GHS 2500.00
Staff ID: ST004 | Name: Boamah | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 10700.00

Martha's 10% Bonus: GHS 350.00
Martha's 15% Bonus: GHS 525.00

EMPLOYEE DESCRIPTIONS
Martha is on a fixed amount.
Kofi worked 170.0 hours.
Owusua made sales of GHS 10000.00
Boamah is on a fixed amount.
```

### In Your README

**1. Which parts of your code show compile-time and run-time polymorphism?**

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The `calculateBonus()` method has two versions: one accepts an `Employee` object, while the other accepts an `Employee` object and a percentage.

Run-time polymorphism is demonstrated through method overriding in the employee subclasses. Each subclass provides its own implementation of methods such as `calculatePay()` and `getRole()`.

**2. Why does each employee print the correct role even though the array type is Employee[]?**

Each object in the array is an instance of a particular employee subclass. When `toString()` calls `getRole()` and `calculatePay()`, Java determines the actual object's overridden methods at runtime. This allows each employee to display the correct role and pay even though the array is declared as `Employee[]`.


## Question 4: Abstraction – Student Notification Service

### How to Run

1. Open the `q4-abstraction` folder in the terminal.
2. Compile the Java files:

```bash
javac *.java
```

3. Run the test program:

```bash
java NotificationTest
```

### Program Output

```text
NOTIFICATION RESULTS
Channel: SMS | Recipient: 0241234567 | Message: Your examination timetable is ... | Cost: GHS 0.05
Channel: SMS | Recipient: 0551234567 | Message: This is a very long notificati... | Cost: GHS 0.10
Failed: Invalid recipient for SMS
Channel: Email | Recipient: student@gmail.com | Message: Your assignment has been recei... | Cost: GHS 0.00
Failed: Invalid recipient for Email
Channel: Push Notification | Recipient: tok_1234567890 | Message: You have a new announcement. | Cost: GHS 0.00

Total Notification Cost: GHS 0.15

SCHEDULED NOTIFICATIONS
SMS scheduled for 2026-12-28 09:00 to 0241234567
SMS scheduled for 2026-12-28 09:00 to 0551234567
Email scheduled for 2026-12-28 09:00 to student@gmail.com
```

### In Your README

**1. What happened when you tried `new Notification(...)`?**

The compiler produced this error:

```text
NotificationTest.java:63: error: Notification is abstract; cannot be instantiated
    Notification test = new Notification("0241234567", "Test message");
                        ^
1 error
```

This happened because `Notification` is an abstract class. Abstract classes cannot be instantiated directly. Objects must be created from concrete subclasses that implement all the required abstract methods.

**2. Why is Notification an abstract class while Schedulable is an interface?**

`Notification` is an abstract class because SMS, email and push notifications share common properties and behaviour, including a recipient, message, getters and the `send()` method. It provides a common foundation for all notification types.

`Schedulable` is an interface because it defines a capability rather than shared data or a common implementation. Only notification types that support scheduling, such as SMS and email, implement it. Push notifications do not.


## AI Tool Usage Declaration
AI tools were used to assist with polishing the explanations and presentation of the README documentation while I contributed my own understanding and knowledge of the concepts.
For the Java code, I independently wrote and worked through most of the basic concepts and implementations. I used AI assistance when I encountered errors, needed help understanding compiler messages, or wanted to improve the clarity and efficiency of my code. AI also helped me debug issues and simplify some implementations without unnecessary lines of code.
I reviewed, tested, and worked through the solutions to ensure I understood how the programs functioned.
