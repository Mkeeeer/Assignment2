Vehicle Management System
1. Project Overview
This project is a very simple Vehicle Management System written in Java.
It demonstrates inheritance, abstraction, method overriding
and relationships between vehicles and drivers.

2. Class Hierarchy
- Vehicle its abstract parent class.
- Car its subclass of Vehicle.
- Motorcycle its subclass of Vehicle.
- Truck its subclass of Vehicle.
- Driver its stores driver information.
- Main its runs the program.
The subclasses inherit common methods from Vehicle and override
the startEngine() and stopEngine() methods.
Private fields are used for encapsulation. Public methods allow
other classes to access the required functionality.
Each vehicle contains a link to a Driver object.
One driver can be assigned to multiple vehicles.

3. How to Compile and Run
Open the terminal in the project folder.

cd src
javac *.java
java Main

4. Program Output
![Program output](docs/screenshots/output.png)

5. Reflection
Inheritance helps me avoid repeating the same code in different
classes. The vehicle class contains common fields and methods
that can be uses by all subclasses.
Method overriding allowed each vehicle to have its own engine
behavior. The main challenge was understanding access modifiers and override
and how classes communicate with each other. I used private
fields and public methods to keep the code simple.