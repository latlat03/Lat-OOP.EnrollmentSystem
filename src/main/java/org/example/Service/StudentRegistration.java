package org.example.Service;

import org.example.Entity.Student;

public class StudentRegistration extends Registration<Student> {

    // Update student by ID
    public void updateStudent(Student student) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getInstructorID().equals(student.getInstructorID())) {
                list.set(i, student);
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void removeStudent(String studentID) {
        boolean removed = list.removeIf(s -> s.getInstructorID().equals(studentID));
        if (removed) {
            System.out.println("Student removed successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    public void add(Student s2) {
    }

    public void displayAll() {
    }
}