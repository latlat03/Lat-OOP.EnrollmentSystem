package org.example.Service;

import org.example.Entity.Person;
import org.example.Entity.Student;

public class Main {
    public static void main(String[] args) {

        StudentRegistration studentReg = new StudentRegistration();
        CourseRegistration courseReg = new CourseRegistration();

        Student s1 = new Student();
        s1.setInstructorID("000123");
        s1.setInstrucName("John Doe");
        s1.setInstrucCourse("Information Technology");

        Student s2 = new Student();
        s2.setInstructorID("000124");
        s2.setInstrucName("Jane Doe");
        s2.setInstrucCourse("Information Technology");

        studentReg.add(s1);
        studentReg.add(s2);

        System.out.println("----- All Students -----");
        studentReg.displayAll();

        Person.Course c1 = new Person.Course();
        c1.setInstructorID("00001");
        c1.setInstrucName("Integrative Programming");
        c1.setInstrucCourse("Information Technology");

        Person.Course c2 = new Person.Course();
        c2.setInstructorID("00002");
        c2.setInstrucName("Database Systems");
        c2.setInstrucCourse("Information Technology");

        courseReg.add(c1);
        courseReg.add(c2);

        System.out.println("----- All Courses -----");
        courseReg.displayAll();

        Student updatedS1 = new Student("000123", "John Smith", "Information Technology");
        studentReg.updateStudent(updatedS1);

        Person.Course updatedC2 = new Person.Course("00002", "Advanced Database Systems", "Information Technology");
        courseReg.updateCourse(updatedC2);

        System.out.println("----- Updated Students -----");
        studentReg.displayAll();

        System.out.println("----- Updated Courses -----");
        courseReg.displayAll();

        studentReg.removeStudent("000124"); // remove Jane Doe
        courseReg.removeCourse("00001"); // remove Integrative Programming

        System.out.println("----- Students After Removal -----");
        studentReg.displayAll();

        System.out.println("----- Courses After Removal -----");
        courseReg.displayAll();
    }
}