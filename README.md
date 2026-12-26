# DCIT 201 Programming I: Assignment 1

**Name:** Attipoe Edmond Kojo  
**Student ID:** 22444378  
**Repository:** https://github.com/xmrattipoe/dcit201-assignment1-java-22444378

Each question is in its own folder and runs on its own. Java 16 or newer is needed (tested with Java 21).

## AI tool statement

NO AI tool was used

## Question 1: Encapsulation

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Valid deposit of 10000: true
Invalid deposit of -50: false
Invalid deposit of 0: false
Withdraw 100 with wrong PIN: false
Withdraw 500 with correct PIN: true
Withdraw 0: false
Transfer 1000 from Ama to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Kofi withdraws 2000 (more than balance): false
Ama withdraws 4000 (breaks daily limit): false
Ama transfers 4000 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12a4: false
Change PIN from 1234 to 4321: true
Withdraw 50 with old PIN: false
Withdraw 50 with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 8450.00
Kofi Boateng (020****543): GHS 1000.00
```

### Why there is no setBalance() and no getPin()

A `setBalance()` method would let any code set the balance to any value, skipping the rules in `deposit()` and `withdraw()`: the PIN check, the balance check, the daily limit and the transaction count. A `getPin()` method would hand the PIN to any code holding the wallet object, which could then withdraw or transfer money. The class only needs to check a PIN, never to give it out.

If `balance` were public, code could write `wallet.balance = 1000000;` to create money, or `wallet.balance = -500;` to leave an impossible balance. Neither change would be checked or counted.

## Question 2: Inheritance

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
Reg: GE-1111-21 | Capacity: 4 | A/C: No
Fare for 20 km: GHS 35.00
```

### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

### Overriding getRegistrationNumber() in Taxi

I added this to `Taxi`, compiled, and then removed it:

```java
@Override
public String getRegistrationNumber() {
    return "X";
}
```

Compiler error:

```
Taxi.java:14: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass may replace it. This guarantees that every vehicle reports the registration number it was created with.

## Question 3: Polymorphism

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Ansah | Commission | GHS 3500.00
I004 | Kwame Asante | Intern | GHS 1200.00
Total payroll: GHS 12200.00
Default bonus for Akosua Owusu: GHS 400.00
15% bonus for Akosua Owusu: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Ansah sold GHS 30000.00
Kwame Asante is on a fixed amount
H005 | Abena Sarpong | Hourly | GHS 3200.00
```

### Compile-time and run-time polymorphism

**Compile-time (overloading):** `Payroll` has two `calculateBonus` methods, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler picks one from the arguments in the call.

**Run-time (overriding):** `HourlyEmployee`, `CommissionEmployee` and `Intern` override methods of `Employee`. The calls to `getRole()` and `calculatePay()` inside `toString()`, and `e.calculatePay()` inside `totalPayroll()`, run the version that belongs to the actual object.

### Why each employee prints the correct role

The type `Employee[]` only controls which methods the compiler allows us to call. Each element is still an `HourlyEmployee`, `Intern` and so on. Java chooses an overridden method while the program runs, based on the object's real class (dynamic dispatch).

## Question 4: Abstraction

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lab moves to Room 2 today. (cost GHS 0.05)
Email to ama@st.ug.edu.gh: Assignment 1 has been posted o... (cost GHS 0.00)
Push to tok_a1b2c3d4e5: Quiz on Friday (cost GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: Reminder: Reminder: Reminder: ... (cost GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
```

### Trying new Notification(...)

I added `Notification n = new Notification("x", "y");` to `main`, compiled, and then removed it:

```
NotificationTest.java:16: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("x", "y");
                         ^
1 error
```

`Notification` is abstract. `getChannel()`, `isValidRecipient()` and `getCost()` have no bodies, so an object of exactly that class would be incomplete. Only concrete subclasses can be created.

### Why an abstract class and an interface

`Notification` is an abstract class because all channels are kinds of notification and share state (`recipient`, `message`) and code (the getters and the `final send()` method). An interface cannot hold instance fields or a constructor, and its methods cannot be `final`.

`Schedulable` is an interface because it describes an ability that only some notifications have. SMS and email implement it and push does not. A class can extend only one class but can implement many interfaces.
