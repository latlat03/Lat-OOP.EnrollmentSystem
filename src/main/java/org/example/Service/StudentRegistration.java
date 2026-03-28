package org.example.Service;

import org.example.Entity.Student;

public class StudentRegistration extends Registration<Student> {

    public void updateStudent(Student student) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getPersonID().equals(student.getPersonID())) {
                list.set(i, student);
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void removeStudent(String studentID) {
        boolean removed = list.removeIf(s -> s.getPersonID().equals(studentID));
        if (removed) {
            System.out.println("Student removed successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }
}