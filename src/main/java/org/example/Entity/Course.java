package org.example.Entity;

public class Course {
    private String courseID;
    private String courseName;
    private String program;

    public Course(String courseID, String courseName, String program) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.program = program;
    }

    public String getCourseID() {
        return courseID;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getProgram() {
        return program;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public String toString() {
        return "Course ID: " + courseID +
                ", Name: " + courseName +
                ", Program: " + program;
    }
}