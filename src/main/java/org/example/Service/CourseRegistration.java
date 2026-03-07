package org.example.Service;

import org.example.Entity.Person;

public class CourseRegistration extends Registration<Person.Course> {

    // Update course by ID
    public void updateCourse(Person.Course course) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getInstructorID().equals(course.getInstructorID())) {
                list.set(i, course);
                System.out.println("Course updated successfully!");
                return;
            }
        }
        System.out.println("Course not found.");
    }

    public void removeCourse(String courseID) {
        boolean removed = list.removeIf(c -> c.getInstructorID().equals(courseID));
        if (removed) {
            System.out.println("Course removed successfully!");
        } else {
            System.out.println("Course not found.");
        }
    }
}