package org.example;

import org.example.Student;
import org.example.Course;

public class Main {
    public static void main(String[] args) {

        // Creating Student objects
        Student s = new Student();
        s.setStudentID("000123");
        s.setStudentName("John Doe");
        s.setProgram("Information Technology");

        Student s1 = new Student();
        s1.setStudentID("000124");
        s1.setStudentName("Jane Doe");
        s1.setProgram("Information Technology");

        // Displaying Student info
        System.out.println("Student Information:");
        System.out.println(s.getStudentID());
        System.out.println(s.getStudentName());
        System.out.println(s.getProgram());

        System.out.println(s1.getStudentID());
        System.out.println(s1.getStudentName());
        System.out.println(s1.getProgram());

        // Creating Course objects
        Course c = new Course();
        c.setCourseID("00001");
        c.setCourseName("Integrative Programming");
        c.setProgram("Information Technology");

        Course c1 = new Course();
        c1.setCourseID("00002");
        c1.setCourseName("Database Systems");
        c1.setProgram("Information Technology");

        // Displaying Course info
        System.out.println("Course Information:");
        System.out.println(c.getCourseID());
        System.out.println(c.getCourseName());
        System.out.println(c.getProgram());

        System.out.println(c1.getCourseID());
        System.out.println(c1.getCourseName());
        System.out.println(c1.getProgram());
    }
}