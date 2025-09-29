# EXERCISE 1 – Design Patterns

This project demonstrates **Behavioral**, **Creational**, and **Structural** design patterns in Java using simple, real-world inspired applications.
Each example highlights **how the design pattern solves a real-world problem**, **why it was chosen**, and **how it works** with class structure and sample input/output.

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

#### ▶️ Sample Run

**Input**

```
Enter order amount: 500  
Choose payment method:  
1. Credit Card  
2. UPI  
3. PayPal  
Your choice: 2
```

**Output**

```
Processing UPI payment of ₹500  
Payment successful! Order placed.
```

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

#### ▶️ Sample Run

**Input**

```
Add Book: "Design Patterns in Java"  
Notify subscribers
```

**Output**

```
[Notification to Alice] New Book Added: Design Patterns in Java  
[Notification to Bob] New Book Added: Design Patterns in Java
```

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

#### ▶️ Sample Run

```
Opening document "Resume.docx"  
[LOG]: Document opened  
Saving document "Resume.docx"  
[LOG]: Document saved
```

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

#### ▶️ Sample Run

**Input**

```
Choose product type: 1. Electronics 2. Clothing 3. Book  
Your choice: 3
```

**Output**

```
Book created: "Clean Code" - Price ₹450  
Added to cart!
```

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

#### ▶️ Sample Run

```
Playing MP3 file: song.mp3  
Playing MP4 file: movie.mp4  
Playing VLC file: lecture.vlc  
Unsupported file format: avi
```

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

#### ▶️ Sample Run

```
Subscribed: Basic Course | Cost: 1000  
Subscribed: Basic Course + Quiz | Cost: 1200  
Subscribed: Basic Course + Quiz + Certification | Cost: 1700  
Subscribed: Basic Course + Quiz + Certification + Mentor Support | Cost: 2700
```

---

## ✅ Why These Patterns?

* **Strategy** → Flexibility in choosing algorithms at runtime.
* **Observer** → Real-time updates and event-driven communication.
* **Singleton** → Centralized resource with one global instance.
* **Factory Method** → Extensible object creation with loose coupling.
* **Adapter** → Reuse existing classes with new incompatible systems.
* **Decorator** → Dynamically extend behavior without altering base classes.

---

## 🚀 How to Run

1. Clone project:

   ```bash
   git clone <repo-url>
   ```
2. Navigate to project folder.
3. Compile sources:

   ```bash
   javac */src/**/*.java
   ```
4. Run each app using:

   ```bash
   java app.FoodOrderingApp
   java app.LibraryApp
   java app.EditorApp
   java app.EcommerceApp
   java app.MediaApp
   java app.LearningApp
   ```

---


