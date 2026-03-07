package org.example;

public class Student extends Instructor {

    public Student() {
        super();
    }

    public Student(String instructorID, String instrucName, String instrucCourse) {
        super(instructorID, instrucName, instrucCourse);
    }

    @Override
    public String toString() {
        return "Student{" +
                "ID='" + getInstructorID() + '\'' +
                ", Name='" + getInstrucName() + '\'' +
                ", Program='" + getInstrucCourse() + '\'' +
                '}';
    }
}