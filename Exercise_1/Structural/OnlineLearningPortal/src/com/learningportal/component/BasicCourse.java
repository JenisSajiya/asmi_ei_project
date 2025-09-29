package com.learningportal.component;

/**
 * The Concrete Component provides a default implementation for the Course.
 * This is the base object we will dynamically add decorators to.
 */
public class BasicCourse implements Course {
    
    @Override
    public String getDescription() {
        return "Basic Course";
    }

    @Override
    public double getCost() {
        return 100.00; // Base cost of the course
    }
}