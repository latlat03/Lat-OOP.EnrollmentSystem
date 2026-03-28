package org.example.Service;

import org.example.Entity.Student;
import org.example.Entity.Course;

public class Main {
    public static void main(String[] args) {

        StudentRegistration studentReg = new StudentRegistration();
        CourseRegistration courseReg = new CourseRegistration();

        // Create students
        Student s1 = new Student("000123", "John Doe", "Information Technology");
        Student s2 = new Student("000124", "Jane Doe", "Information Technology");

        studentReg.add(s1);
        studentReg.add(s2);

        System.out.println("----- All Students -----");
        studentReg.displayAll();

        // Create courses
        Course c1 = new Course("00001", "Integrative Programming", "Information Technology");
        Course c2 = new Course("00002", "Database Systems", "Information Technology");

        courseReg.add(c1);
        courseReg.add(c2);

        System.out.println("----- All Courses -----");
        courseReg.displayAll();

        // Update
        Student updatedS1 = new Student("000123", "John Smith", "Information Technology");
        studentReg.updateStudent(updatedS1);

        Course updatedC2 = new Course("00002", "Advanced Database Systems", "Information Technology");
        courseReg.updateCourse(updatedC2);

        System.out.println("----- Updated Students -----");
        studentReg.displayAll();

        System.out.println("----- Updated Courses -----");
        courseReg.displayAll();

        // Remove
        studentReg.removeStudent("000124");
        courseReg.removeCourse("00001");

        System.out.println("----- Students After Removal -----");
        studentReg.displayAll();

        System.out.println("----- Courses After Removal -----");
        courseReg.displayAll();
    }
}