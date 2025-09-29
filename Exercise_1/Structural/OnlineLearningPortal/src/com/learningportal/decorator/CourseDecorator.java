package com.learningportal.decorator;

import com.learningportal.component.Course;

/**
 * The abstract Decorator class. It implements the Course interface and holds a
 * reference to a Course object, which it "decorates."
 */
public abstract class CourseDecorator implements Course {
    protected Course decoratedCourse;

    public CourseDecorator(Course decoratedCourse) {
        this.decoratedCourse = decoratedCourse;
    }

    @Override
    public String getDescription() {
        return decoratedCourse.getDescription();
    }

    @Override
    public double getCost() {
        return decoratedCourse.getCost();
    }
}