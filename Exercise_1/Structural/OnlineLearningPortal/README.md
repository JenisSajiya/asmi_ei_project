Online Learning Portal – Decorator Pattern

Use Case
An online learning platform allows users to subscribe to a base course, and optionally add extra features like quizzes, certifications, or mentoring. Instead of modifying the base course class, decorators are used to extend functionality dynamically.

Design Pattern
Decorator Pattern

Attaches additional responsibilities to an object dynamically without modifying its structure.

How it Relates to the Use Case

Course is the base component.

QuizDecorator, CertificationDecorator, MentorSupportDecorator dynamically add extra features to the base course.

Classes

Course: Interface with method getDescription() and getCost().

BasicCourse: Concrete class for base course.

CourseDecorator: Abstract decorator class.

QuizDecorator, CertificationDecorator, MentorSupportDecorator: Concrete decorators adding features.

LearningApp: Main class to demonstrate course subscription with add-ons.