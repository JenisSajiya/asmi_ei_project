Document Editor – Singleton Pattern

Use Case
A document editor application requires a single logging system to track all user actions (like open, edit, save). There must be only one instance of the logger throughout the system.

Design Pattern
Singleton Pattern

Ensures that a class has only one instance and provides a global point of access to it.

How it Relates to the Use Case

Logger is the Singleton class that records all actions across the application.

Guarantees centralized, consistent logging.

Classes

Logger: Singleton class with getInstance() method.

Document: Represents editable document with methods like open(), save().

EditorApp: Main class where user edits documents, while logger tracks actions.