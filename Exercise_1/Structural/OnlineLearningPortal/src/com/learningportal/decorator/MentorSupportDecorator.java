package com.learningportal.decorator;

import com.learningportal.component.Course;

/**
 * Concrete Decorator for adding Mentor Support.
 */
public class MentorSupportDecorator extends CourseDecorator {

    public MentorSupportDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Mentor Support";
    }

    @Override
    public double getCost() {
        return super.getCost() + 75.00; // Additional cost for mentor support
    }
}