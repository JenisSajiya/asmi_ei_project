# EXERCISE 1 – Design Patterns

This project demonstrates **Behavioral**, **Creational**, and **Structural** design patterns in Java using simple, real-world inspired applications.

---

## 🟦 BEHAVIORAL DESIGN PATTERNS

### 1. Online Food Ordering System – Strategy Pattern

#### 📌 Use Case

A console-based application where customers can order food and select a **payment method** at checkout (Credit Card, UPI, PayPal). The choice is made **dynamically at runtime**, giving flexibility to the user.

#### 📐 Design Pattern: **Strategy Pattern**

* Defines a family of algorithms (payment methods).
* Encapsulates each algorithm.
* Makes them interchangeable without modifying the main application logic.

#### 🔗 Relation to the Use Case

* **Context** → `PaymentContext` (selects strategy at runtime).
* **Strategy Interface** → `PaymentStrategy` (defines `pay(amount)`).
* **Concrete Strategies** → `CreditCardPayment`, `UPIPayment`, `PayPalPayment`.

#### 🏛️ Classes

* `PaymentStrategy` → Interface for payment methods.
* `CreditCardPayment`, `UPIPayment`, `PayPalPayment` → Implement different payment strategies.
* `PaymentContext` → Executes the chosen payment method.
* `FoodOrderingApp` → Main class to place orders.

---

### 2. Library Management Notifications – Observer Pattern

#### 📌 Use Case

A **Library Management System** where members can subscribe for notifications.
Whenever a **new book** is added, all subscribed members are **notified automatically**.

#### 📐 Design Pattern: **Observer Pattern**

* Defines a **one-to-many dependency** between objects.
* When subject (Library) changes, all observers (Members) are updated.

#### 🔗 Relation to the Use Case

* **Subject** → `Library` manages books and members.
* **Observers** → `LibraryMember` receives updates.

#### 🏛️ Classes

* `Observer` → Interface with `update(book)`.
* `LibraryMember` → Implements Observer.
* `Library` → Maintains observer list, notifies on changes.
* `LibraryApp` → Main app to add books and demonstrate notifications.

---

## 🟩 CREATIONAL DESIGN PATTERNS

### 1. Document Editor – Singleton Pattern

#### 📌 Use Case

A **document editor** requires a **single logger instance** to track user actions (open, edit, save).
Ensures that **only one logger** exists across the system.

#### 📐 Design Pattern: **Singleton Pattern**

* Ensures only **one instance** of a class.
* Provides a **global point of access**.

#### 🔗 Relation to the Use Case

* **Logger** → Singleton class.
* Used everywhere in the editor to log actions consistently.

#### 🏛️ Classes

* `Logger` → Singleton with `getInstance()`.
* `Document` → Methods: `open()`, `save()`.
* `EditorApp` → Demonstrates editing and logs actions.

---

### 2. E-commerce Product Factory – Factory Method

#### 📌 Use Case

An **e-commerce app** lets users browse/purchase products (Electronics, Clothing, Books).
Instead of directly creating objects, a **Factory** decides which product to create.

#### 📐 Design Pattern: **Factory Method**

* Provides an interface for creating objects.
* Subclasses decide which object to instantiate.

#### 🔗 Relation to the Use Case

* **Factory** → `ProductFactory` creates `Electronics`, `Clothing`, or `Book`.
* Makes it easy to **extend categories** later.

#### 🏛️ Classes

* `Product` → Abstract class with `name`, `price`.
* `Electronics`, `Clothing`, `Book` → Concrete product classes.
* `ProductFactory` → Creates product objects.
* `EcommerceApp` → Main simulation.

---

## 🟨 STRUCTURAL DESIGN PATTERNS

### 1. Media Player – Adapter Pattern

#### 📌 Use Case

A **media player** supports only **MP3**.
Requirement → Add support for **MP4** and **VLC** without modifying the original `AudioPlayer`.

#### 📐 Design Pattern: **Adapter Pattern**

* Converts interface of one class into another expected by clients.
* Allows **incompatible classes to work together**.

#### 🔗 Relation to the Use Case

* **Target** → `MediaPlayer` interface.
* **Adaptee** → `MP4Player`, `VLCPlayer`.
* **Adapter** → `MediaAdapter`.
* **Client** → `AudioPlayer`.

#### 🏛️ Classes

* `MediaPlayer` → Interface.
* `AudioPlayer` → Supports MP3.
* `MediaAdapter` → Bridges MP4/VLC to `MediaPlayer`.
* `MP4Player`, `VLCPlayer` → Advanced players.
* `MediaApp` → Main app.

---

### 2. Online Learning Portal – Decorator Pattern

#### 📌 Use Case

A platform where students **subscribe to courses**.
They can add **extra features dynamically** (Quizzes, Certification, Mentoring).

#### 📐 Design Pattern: **Decorator Pattern**

* Attaches **additional responsibilities** to an object **dynamically**.
* Avoids modifying base class.

#### 🔗 Relation to the Use Case

* **Component** → `Course` interface.
* **Concrete Component** → `BasicCourse`.
* **Decorator** → `CourseDecorator`.
* **Concrete Decorators** → `QuizDecorator`, `CertificationDecorator`, `MentorSupportDecorator`.

#### 🏛️ Classes

* `Course` → Interface with `getDescription()`, `getCost()`.
* `BasicCourse` → Base course.
* `CourseDecorator` → Abstract decorator.
* `QuizDecorator`, `CertificationDecorator`, `MentorSupportDecorator` → Add-ons.
* `LearningApp` → Demonstrates subscription with add-ons.

---

## ✅ Why These Patterns?

* **Strategy** → Flexibility in choosing algorithms at runtime.
* **Observer** → Real-time updates and event-driven communication.
* **Singleton** → Centralized resource with one global instance.
* **Factory Method** → Extensible object creation with loose coupling.
* **Adapter** → Reuse existing classes with new incompatible systems.
* **Decorator** → Dynamically extend behavior without altering base classes.

---
# EXERCISE 2 – Mini Project

## 🏠 SMART HOME SYSTEM  
(Problem Statement Number: 4)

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

## 🏛️ Architectural Excellence & Design Decisions  

This project was built with a strong emphasis on creating **clean, scalable, and maintainable code**.  
The following **principles and patterns** were key to the architecture.  

---

## 🧩 Design Patterns Used  

### 1. Factory Method Pattern (Creational)  
**Purpose:** To create instances of various device types without specifying their exact classes.  
This pattern provides a way to instantiate objects based on type.  

**Relation to Use Case:** Facilitates the creation of devices (Lights, Thermostats, Door Locks) dynamically based on user input.  

**Classes Involved:** `DeviceFactory` is the factory class responsible for creating instances of different device types.  

---

### 2. Proxy Pattern (Structural)  
**Purpose:** To control access to the real devices and manage interactions.  
The proxy class wraps the real device and provides additional functionality like logging.  

**Relation to Use Case:** Ensures controlled access and adds logging for device interactions.  

**Classes Involved:** `DeviceProxy` provides access control and logging for the real devices.  

---

### 3. Observer Pattern (Behavioral)  
**Purpose:** To create a one-to-many dependency between objects.  
This pattern allows the **Smart Home Hub (Subject)** to manage a list of registered devices (Observers).  

**Relation to Use Case:** Allows devices to be dynamically added or removed from the central hub's management list.  

**Classes Involved:**  
* `Subject` → Manages observers.  
* `Observer` → Interface for updates.  
* `Device` → Implements `Observer`.  

---

### 4. Command Pattern (Implicit Behavioral)  
**Purpose:** To encapsulate a request as an object, allowing it to be executed later or triggered by conditions.  

**Relation to Use Case:** Encapsulates scheduling and trigger actions, making it easier to manage device commands.  

**Classes Involved:** `Schedule` and `Trigger` represent deferred operations.  

---

## 🧭 SOLID Principles  

The entire codebase is designed around the **SOLID principles** to ensure a robust and flexible architecture.  

* **Single Responsibility Principle**: Each class has a single, well-defined purpose.  
* **Open/Closed Principle**: The system is open for extension but closed for modification.  
* **Liskov Substitution Principle**: All device types can be used interchangeably through the `IDevice` interface.  
* **Interface Segregation Principle**: Interfaces are lean and focused.  
* **Dependency Inversion Principle**: The system depends on abstractions, not concrete implementations.  

---

## 🗂️ Classes and Their Responsibilities  

* **`Main.java`**: Entry point of the application; handles user interaction.  
* **`SmartHomeHub.java`**: Central hub for managing devices, schedules, and triggers.  
* **`Device.java`**: Abstract class defining properties and methods common to all devices.  
* **`Light.java`**: Concrete implementation of `Device` for lights.  
* **`Thermostat.java`**: Concrete implementation of `Device` for thermostats.  
* **`DoorLock.java`**: Concrete implementation of `Device` for door locks.  
* **`DeviceFactory.java`**: Factory class for creating device instances.  
* **`DeviceProxy.java`**: Proxy class wrapping real devices to control access and provide logging.  
* **`Subject.java`**: Manages observers (devices) and notifies them of changes.  
* **`Observer.java`**: Interface for device status updates.  
* **`Schedule.java`**: Represents scheduling information for devices.  
* **`Trigger.java`**: Represents triggers that automate device actions based on conditions.  

---

## 📊 Class Diagram

[Smart Home System Class Diagram] (Asmitha_EI_project\Exercise_2\SmartHomeSystem\Class_diagram\smart_home_class_diagram.png)

---

## 🛠️ Tech Stack  

* **Programming Language**: Java 17 – The primary language for implementing the Smart Home System.  
* **JDK Version**: Built using **Java Development Kit (JDK) 17**.  
* **Build & Execution**: Compiled using **javac**, executed using the **Java Runtime (java)**.  
* **Version Control**: **Git** for version control to track changes and manage the codebase.  

---


📞 Contact Information
Gmail: asmithanellaikumar@gmail.com









