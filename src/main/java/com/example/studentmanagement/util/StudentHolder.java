package com.example.studentmanagement.util;

import com.example.studentmanagement.model.Student;

/**
 * Simple singleton to pass the selected Student between scenes.
 */
public class StudentHolder {

    private static StudentHolder instance;
    private Student student;

    private StudentHolder() {}

    public static StudentHolder getInstance() {
        if (instance == null) instance = new StudentHolder();
        return instance;
    }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public void clear() { this.student = null; }
    public boolean isEditing() { return student != null; }
}
