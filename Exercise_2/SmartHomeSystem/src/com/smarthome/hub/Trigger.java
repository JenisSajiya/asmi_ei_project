package com.smarthome.hub;

public class Trigger {
    private final String condition;
    private final String action;

    public Trigger(String condition, String action) {
        this.condition = condition;
        this.action = action;
    }

    // THE FIX: Added the missing getter for the condition.
    public String getCondition() {
        return condition;
    }

    // THE FIX: Added the missing getter for the action.
    public String getAction() {
        return action;
    }

    @Override
    public String toString() {
        return String.format("{condition: \"%s\", action: \"%s\"}", condition, action);
    }
}
