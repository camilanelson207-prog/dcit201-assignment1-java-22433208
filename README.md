# dcit201-assignment1-java-22433208

| **Name** | Camila Awurakua Nelson |
| **Student ID** | 22433208 |
| **Repository** | https://github.com/camilanelson207-prog/dcit201-assignment1-java-22433208 |

## Question 1: Encapsulation (Mobile Money Wallet) 

## How to run
cd q1-encapsulation
javac *.java
java WalletTest

## Output

java WalletTest
Deposit 300:    true
Deposit -5:   false
Balance:        300.0
Withdraw 50:   false
Withdraw 75:   true
Balance:    225.0
Transfer 25:    true
Jessica's Balance now:     200.0
Alessandra's balance now   25.0
Alessandra Withdraw 100 (more than balance):    false
Deposit 6000:    true
Withdraw 4901 (exceeds daily limit):     false
Change 2234 -> 1818:       true
Does old pin work?     false
Does the new pin work  true
Change Pin to 144:    false
Invalid phone number
Jessica's Final Wallet Details:   Jessica Neves (050****441): GHS 6155.00
Alessandra's Final Wallet Details:    Alessandra James (024****431): GHS 25.00

### README Answers

Explain why the class has no setBalance() and no getPin(), and what could go wrong if balance where public.

The MoMoWallet class does not have a getPin() method because a PIN is generally private. Thus, it would be innapropriate to allow other classes to access those pins because it holds the users private information.

The class does not have a setBalalnce() method because the balance can only be modified with the methods deposit(), transfer(), and withdraw(). If balance was public, it would give access to anyone to change manipulate a users balance. Making the wallet unsafe.

In Conclusion, encapsulation protects data in the wallet and gauranteed that all transactions follow the required rules and regulations.

---

## Question 2: Inheritance (Transport Fares)

### How to run

cd q2-inheritance
javac *.java
java VehicleTest

### Output

java VehicleTest
Reg:  CR-4328-20| Capacity:   15| Route: Tema-Ashaiman
Fare: GHS   21.0

Reg:  GR-7612-26| Capacity:   4 | A/C :    Yes
Fare: GHS   30.0

Reg:  EA-1254-23| Capacity:   40| Company:   STC
Fare: GHS   210.0

Reg:  GR-4020-26| Capacity:   70| Company:   VVIP | WiFi:   Yes
Fare: GHS   5220.0

### Class hierarchy and answers for README

Draw the class hierarchy as a simple text diagram. Then try to override getRegistrationnumber() in Taxo, paste the compiler error, and explain it.

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
   └── VipBus

Compilation error:
javac Taxi.java Vehicle.java
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber(){
^
overridden method is final
1 error

The reason for the compilation error is that in the Vehicle class, the method uses the final keyword, it is public final String getRegistrationNumber(). When teh final keyword is used it means that no subclass can change it. So when Java checked the code at compile time, it rejected it before the program could run as no subclass should be able to override it.

---

## Question 3 : Polymorphism (Staff Payroll)

cd q3-polymorphism
javac *.java
java PayrollTest

### Output

java PayrollTest
S001 | kwadwo sheldon | Salaried | GHS 15000.0
S004 | James Riley | Hourly | GHS 2625.0
S012 | Christine Kelly | Commission | GHS 30000.0
S002 | Simon Cowell | Intern | GHS 1200.0
GHS 48825.0
Normal Bonus (10%):   GHS 1500.0
Custom Bonus (20%):   GHS 3000.0
kwadwo sheldon is on a  fixed amount
James Rileyworked170.0hours
Christine Kelly sold GHS 50000.0 worth of goods
Simon Cowell is on a  fixed amount
Say which parts of your code show compile-time polymorphism and which show run-time polymorphism. Explain why each employee prints the correct role even though the array type is Employee[].

### Answers for README

Say which parts of your code show compile-time polymorphism and which show run-time polymorphism. Explain why each employee prints the correct role even though the array type is Employee[]

The parts of my code that show compile-time polymorphism are the two calculateBonus methods in the Payroll class. They have the same name but different parameters.
calulculateBonus(Employee e)
calculateBonus(Employee e, double percent)

The parts of my code that show run-time polymorphism are overidden in the subclasses.
calculatePay() - overidden in HourlyEmployee and CommissionEmployee

getRole() - overidden in HourlyEmployee, CommissionEmployee and Intern

toString() is in Employee, but it calls getRole() and calculatePay().Therefore any changes to the outputs of those methods will change with the actual object.

The array type Employee[] describes how objects are stored and doesn't change the objects. Overidden methods like getRole() are called and only the object is looked at. It will not run the declared type of the object bur rather the class's version of the object. This happens in Employee.toString(). Java will run it and return Employee details.

---

## Question 4: Abstraction (Student Notification Servie)

### How to run
cd q4-abstraction
javac *.java
java NotificationTest

### Output

java NotificationTest
SMS | 0554332012 | Find your attatched exam timet... | GHS 0.05
SMS | 0245559781 | Dear student, we wish to infor... | GHS 0.1
FAILED [SMS]: invalid recipient ' 05578'
Email | jhusticemensah05@st.ug.edu.gh | Pending assignment for DCIT 20... | GHS 0.0
FAILED [Email]: invalid recipient ' dquansah211.st.ug.edu.gh'
FAILED [Push]: invalid recipient ' token_9f3euhd753d23'
Push | tok_h630dbj39 | Token is short | GHS 0.0

Total cost:  GHS 0.15000000000000002
SMS to 0554332012 schedule for 2026-12-23 09:00
SMS to 0245559781 schedule for 2026-12-23 09:00
Email to jhusticemensah05@st.ug.edu.gh schedule for 2026-12-23 09:00

### Answers for README
Try new Notification(...) in main, paste the compiler error, and explain it. Explain why notification is an abstract class while Schedulable is an interface.

Notification n = new Notification("0207007431", "Hii"); 
This line was added to the start of main in NotificationTest.java.

NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
Notification n = new Notification("0207007431", "Hii");
^
This was the error that was given when compiled

The reason for the error is that Notification is declared as abstarct. In Java, abstract classes can not have objects made from them, thus it is incomplete on purpose.

Notification is an abstract class because the three channels are all types of notification so they will share the  same methods and codes.

Schedulable is an interface because scheduling is only used by some notifications not all. An interface ony allows a class to use it's methods if it implements. In this case, classes that have implements Schedulable can use scheduling.

## Use of AI tools
I used Claude AI to help me identify errors in my code for questions 1,3 and 4