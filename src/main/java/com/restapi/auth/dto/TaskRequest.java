package com.restapi.auth.dto;

public class TaskRequest {

    private String title;
    private String description;
    private int priority;
    private boolean completed;  // <-- REQUIRED FIELD

    // ---------- GETTERS ---------- //

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isCompleted() {   // <-- REQUIRED GETTER
        return completed;
    }

    // ---------- SETTERS ---------- //

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setCompleted(boolean completed) {  // <-- REQUIRED SETTER
        this.completed = completed;
    }
}
