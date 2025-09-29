package com.learningportal.decorator;

import com.learningportal.component.Course;

/**
 * Concrete Decorator for adding a Certificate.
 */
public class CertificationDecorator extends CourseDecorator {

    public CertificationDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Certificate of Completion";
    }

    @Override
    public double getCost() {
        return super.getCost() + 50.00; // Additional cost for the certificate
    }
}