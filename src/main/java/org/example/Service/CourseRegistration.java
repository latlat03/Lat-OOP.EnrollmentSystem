package org.example.Service;

import org.example.Course;
import java.util.ArrayList;

public class CourseRegistration {

    private ArrayList<Course> courseList = new ArrayList<>();

    // Save a course
    public void save(Course course) {
        courseList.add(course);
        System.out.println("Course added successfully!");
    }

    // Display all courses
    public void displayAll() {
        if (courseList.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        for (Course c : courseList) {
            System.out.println("Course ID: " + c.getCourseID());
            System.out.println("Course Name: " + c.getCourseName());
            System.out.println("Program: " + c.getProgram());
            System.out.println("------------------");
        }
    }

    // Update a course
    public void updateCourse(Course course) {
        boolean found = false;
        for (int i = 0; i < courseList.size(); i++) {
            if (courseList.get(i).getCourseID().equals(course.getCourseID())) {
                courseList.set(i, course);
                System.out.println("Course updated successfully!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Course not found.");
        }
    }

    // Remove a course
    public void removeCourse(Course course) {
        boolean removed = courseList.removeIf(c -> c.getCourseID().equals(course.getCourseID()));
        if (removed) {
            System.out.println("Course removed successfully!");
        } else {
            System.out.println("Course not found.");
        }
    }
}