package org.example.Entity;

public class Student extends Person {
    private String program;

    public Student(String personID, String personName, String program) {
        super(personID, personName);
        this.program = program;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    @Override
    public String toString() {
        return "Student ID: " + getPersonID() +
                ", Name: " + getPersonName() +
                ", Program: " + program;
    }
}