package com.learningportal.decorator;

import com.learningportal.component.Course;

/**
 * Concrete Decorator for adding Quizzes.
 */
public class QuizDecorator extends CourseDecorator {

    public QuizDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Quizzes";
    }

    @Override
    public double getCost() {
        return super.getCost() + 25.00; // Additional cost for quizzes
    }
}