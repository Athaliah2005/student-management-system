package com.example.studentmanagement.model;

import javafx.beans.property.*;

public class Student {

    private final IntegerProperty id;
    private final StringProperty  name;
    private final StringProperty  course;
    private final StringProperty  yearLevel;

    public Student(int id, String name, String course, String yearLevel) {
        this.id        = new SimpleIntegerProperty(id);
        this.name      = new SimpleStringProperty(name);
        this.course    = new SimpleStringProperty(course);
        this.yearLevel = new SimpleStringProperty(yearLevel);
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public int    getId()        { return id.get(); }
    public String getName()      { return name.get(); }
    public String getCourse()    { return course.get(); }
    public String getYearLevel() { return yearLevel.get(); }

    // ── Setters ──────────────────────────────────────────────────────────────
    public void setName(String name)           { this.name.set(name); }
    public void setCourse(String course)       { this.course.set(course); }
    public void setYearLevel(String yearLevel) { this.yearLevel.set(yearLevel); }

    // ── Property accessors (required by TableView) ────────────────────────────
    public IntegerProperty idProperty()        { return id; }
    public StringProperty  nameProperty()      { return name; }
    public StringProperty  courseProperty()    { return course; }
    public StringProperty  yearLevelProperty() { return yearLevel; }
}
