# EXERCISE 2 – Mini Project

## 🏠 Smart Home System  

---

### 📌 Use Case Overview  
The **Smart Home System** is a console-based application designed to simulate a smart home environment.  
It enables users to control various smart devices through a **central hub**.  

The system supports:  
* Managing devices (Lights, Thermostats, Door Locks).  
* Scheduling their operations.  
* Automating tasks based on predefined triggers.  

---

### ⚙️ Functionalities  

* **Device Management**: Add, remove, and control devices (Lights, Thermostats, Door Locks).  
* **Scheduling**: Set activation/deactivation schedules for devices.  
* **Automation**: Create triggers based on conditions to automate device actions.  
* **Device Status**: View the current status of all devices.  

---

## 📊 Class Diagram

[Smart Home System Class Diagram] (Asmitha_EI_project\Exercise_2\SmartHomeSystem\Class_diagram\smart_home_class_diagram.png)

---

### 🛠️ Tech Stack  

* **Programming Language**: Java 17. The primary language used for implementing the Smart Home System.  
* **JDK Version**: Project is developed using **Java Development Kit (JDK) 17**.  
* **Build and Execution**: Compiled with **javac**, executed with **java runtime**.  
* **Version Control**: **Git** is used for version control.  

---

## 🏛️ Architectural Excellence & Design Decisions  

This project was built with a strong emphasis on creating **clean, scalable, and maintainable code**.  
The following **principles and patterns** were key to the architecture.  

---

## 🧩 Design Patterns Used  

### 1. Factory Method Pattern (Creational)  
* **Purpose**: To create instances of various device types without specifying their exact classes.  
* **Relation to Use Case**: Facilitates the creation of devices dynamically based on user input.  
* **Classes Involved**: `DeviceFactory`  

### 2. Proxy Pattern (Structural)  
* **Purpose**: To control access to the real devices and manage interactions.  
* **Relation to Use Case**: Adds logging and controlled access for devices.  
* **Classes Involved**: `DeviceProxy`  

### 3. Observer Pattern (Behavioral)  
* **Purpose**: One-to-many dependency between hub and devices.  
* **Relation to Use Case**: Central hub notifies devices dynamically.  
* **Classes Involved**: `Subject`, `Observer`, `Device`  

### 4. Command Pattern (Implicit Behavioral)  
* **Purpose**: Encapsulates scheduling and trigger requests as objects.  
* **Relation to Use Case**: Allows deferred and condition-based device commands.  
* **Classes Involved**: `Schedule`, `Trigger`  

---

## 🧭 SOLID Principles  

* **S** – Each class has a single purpose.  
* **O** – Open for extension, closed for modification.  
* **L** – All devices follow the `IDevice` abstraction.  
* **I** – Interfaces are lean and specific.  
* **D** – System depends on abstractions, not concrete classes.  

---

## 🗂️ Classes and Their Responsibilities  

* **`Main.java`** → Entry point of the application; handles user interaction.  
* **`SmartHomeHub.java`** → Central hub for managing devices, schedules, triggers.  
* **`Device.java`** → Abstract base class for all devices.  
* **`Light.java`** → Concrete device: Light.  
* **`Thermostat.java`** → Concrete device: Thermostat.  
* **`DoorLock.java`** → Concrete device: Door Lock.  
* **`DeviceFactory.java`** → Creates device instances.  
* **`DeviceProxy.java`** → Wraps device with logging and access control.  
* **`Subject.java`** → Manages observers.  
* **`Observer.java`** → Observer interface.  
* **`Schedule.java`** → Scheduling logic.  
* **`Trigger.java`** → Trigger automation logic.  

---

## 🚀 How to Compile and Run  

**Prerequisites**: JDK 17 or higher  

1️⃣ Navigate to the project root:  
```bash
cd path/to/SmartHomeSystem
````

2️⃣ Compile all Java files:

```powershell
# Windows PowerShell
javac -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
```

3️⃣ Run the application:

```bash
java -cp out com.smarthome.main.Main
```

---

## 📌 Sample Input & Output

### (Application Starts)

```
Light with ID 1 added.  
Thermostat with ID 2 added.  
Door with ID 3 added.  
```

### Main Menu Display

```
===== Smart Home System Menu =====
1. Add Device
2. Remove Device
3. Turn On Device
4. Turn Off Device
5. View All Device Statuses
6. Add Automation Trigger
7. Add Schedule
8. View All Schedules
9. View All Triggers
10. Set Thermostat Temperature
11. Exit
==================================
Enter your choice:
```

---

### Input → 5 (View All Device Statuses)

```
--- Current Device Statuses ---
Light (ID: 1) is Off.
Thermostat (ID: 2) is On at 70 degrees.
Door (ID: 3) is Locked.
-------------------------------
```

---

### Input → 3 (Turn On Device)

```
Enter device ID to turn on: > 1
Device 1 turned on.
```

### Input → 5 (View All Device Statuses)

```
--- Current Device Statuses ---
Light (ID: 1) is On.
Thermostat (ID: 2) is On at 70 degrees.
Door (ID: 3) is Locked.
-------------------------------
```

---

### Input → 6 (Add Automation Trigger)

```
Enter condition (e.g., 'temperature > 75'): > temperature > 75
Enter action (e.g., 'turnOff(1)'): > turnOff(1)
Trigger added.
```

---

### Input → 10 (Set Thermostat Temperature)

```
Enter thermostat device ID: > 2
Enter new temperature: > 80
Temperature for thermostat 2 set to 80.
```

---

### Input → 9 (View All Triggers)

```
--- Current Automation Triggers ---
1. Condition: temperature > 75 | Action: turnOff(1)
----------------------------------
```

---

### Input → 7 (Add Schedule)

```
Enter device ID: > 2
Enter time (HH:MM): > 09:30
Enter command (Turn on / Turn off): > Turn off
Schedule added.
```

---

### Input → 8 (View All Schedules)

```
--- Current Schedules ---
1. Device: 2 | Time: 09:30 | Command: Turn off
--------------------------
```

---

### Input → 5 (View All Device Statuses, after trigger fired)

```
TRIGGER FIRED: temperature > 75

--- Current Device Statuses ---
Light (ID: 1) is Off.
Thermostat (ID: 2) is On at 80 degrees.
Door (ID: 3) is Locked.
-------------------------------
```

---

### Input → 11 (Exit)

```
Exiting Smart Home System. Goodbye!
```

---

```

---
