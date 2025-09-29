🏠 Smart Home System
Use Case Overview
The Smart Home System is a console-based application designed to simulate a smart home environment. It enables users to control various smart devices through a central hub. The system supports managing devices (lights, thermostats, door locks), scheduling their operations, and automating tasks based on predefined triggers.

Functionalities
Device Management: Add, remove, and control devices (Lights, Thermostats, Door Locks).

Scheduling: Set activation/deactivation schedules for devices.

Automation: Create triggers based on conditions to automate device actions.

Device Status: View the current status of all devices.

🛠️ Tech Stack
Programming Language: Java 17. The primary language used for implementing the Smart Home System. Java's object-oriented principles and robust ecosystem support the design patterns and architecture used in this project.

JDK Version: The project is developed using Java Development Kit (JDK) version 17, providing a stable and feature-rich environment.

Build and Execution: Standard Java Compiler (javac) is used to compile the source code, and the Java Runtime (java) executes the application.

Version Control: Git is used for version control, allowing tracking of changes and management of the codebase.

🏛️ Architectural Excellence & Design Decisions
This project was built with a strong emphasis on creating clean, scalable, and maintainable code. The following principles and patterns were key to the architecture.

🧩 Design Patterns Used
1. Factory Method Pattern (Creational)
Purpose: To create instances of various device types without specifying their exact classes. This pattern provides a way to instantiate objects based on type.

Relation to Use Case: Facilitates the creation of devices (Lights, Thermostats, Door Locks) dynamically based on user input.

Classes Involved: DeviceFactory is the factory class responsible for creating instances of different device types.

2. Proxy Pattern (Structural)
Purpose: To control access to the real devices and manage interactions. The proxy class wraps the real device and provides additional functionality like logging.

Relation to Use Case: Ensures controlled access and adds logging for device interactions.

Classes Involved: DeviceProxy provides access control and logging for the real devices.

3. Observer Pattern (Behavioral)
Purpose: To create a one-to-many dependency between objects. This pattern allows the Smart Home Hub (Subject) to manage a list of registered devices (Observers).

Relation to Use Case: Allows devices to be dynamically added or removed from the central hub's management list.

Classes Involved: Subject (manages observers), Observer (interface for updates), and Device (implements Observer).

4. Command Pattern (Implicit Behavioral)
Purpose: To encapsulate a request as an object, allowing it to be executed at a later time or triggered by conditions.

Relation to Use Case: Encapsulates scheduling and trigger actions, making it easier to manage device commands.

Classes Involved: Schedule and Trigger represent deferred operations.

SOLID Principles
The entire codebase is designed around the SOLID principles to ensure a robust and flexible architecture.

Single Responsibility Principle: Each class has a single, well-defined purpose.

Open/Closed Principle: The system is open for extension but closed for modification.

Liskov Substitution Principle: All device types can be used interchangeably through the IDevice interface.

Interface Segregation Principle: Interfaces are lean and focused.

Dependency Inversion Principle: The system depends on abstractions, not concrete implementations.

🗂️ Classes and Their Responsibilities
Main.java: The entry point of the application; handles all user interaction.

SmartHomeHub.java: The central hub for managing devices, schedules, and triggers.

Device.java: An abstract class defining properties and methods common to all devices.

Light.java: Concrete implementation of Device for light devices.

Thermostat.java: Concrete implementation of Device for thermostat devices.

DoorLock.java: Concrete implementation of Device for door lock devices.

DeviceFactory.java: Factory class for creating device instances.

DeviceProxy.java: Proxy class that wraps around real devices to control access and provide logging.

Subject.java: Manages observers (devices) and notifies them of changes.

Observer.java: Observer interface for device status updates.

Schedule.java: Represents scheduling information for devices.

Trigger.java: Represents triggers that automate device actions based on conditions.

🚀 How to Compile and Run
This project is built with standard Java and requires no external dependencies. It can be compiled and run directly from the command line.

Prerequisites:

JDK 17 or higher.

Instructions:

Navigate to the project's root directory (SmartHomeSystem).

cd path/to/SmartHomeSystem

Compile all Java files. This command recursively finds all .java files in the src directory and places the compiled .class files into a new out directory.

# For Windows PowerShell
javac -d out (Get-ChildItem src -Recurse -Filter *.java).FullName

Run the application.

java -cp out com.smarthome.main.Main

🎮 Sample Walkthrough
Below is a sample session demonstrating how to use the system's core features.

System initialized. Light (ID 1), Thermostat (ID 2).

===== Smart Home System Menu =====
1. Add Device
...
11. Exit
===================================
Enter your choice: > 9
Enter trigger condition (e.g., temperature > 75): > temperature > 80
Enter trigger action (e.g., turnOff(1)): > turnOff(1)
Trigger added.

===== Smart Home System Menu =====
...
Enter your choice: > 5
Enter thermostat device ID: > 2
Enter new temperature: > 85
Temperature for device 2 set to 85.
Sep 29, 2025 9:49:00 AM com.smarthome.hub.SmartHomeHub executeTriggerAction
INFO: TRIGGER FIRED: Condition met. Executing action: turnOff(1)
Sep 29, 2025 9:49:00 AM com.smarthome.patterns.proxy.DeviceProxy turnOff
INFO: Accessing device 1 to turn OFF.

===== Smart Home System Menu =====
...
Enter your choice: > 6

--- Status Report ---
"Light 1 is Off. Thermostat is set to 85 degrees."

===== Smart Home System Menu =====
...
Enter your choice: > 11

Exiting Smart Home System. Goodbye!
