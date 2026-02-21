package org.example.Service;
import org.example.Student;

import java.util.ArrayList;

public class StudentRegistration {
    private ArrayList<Student> studentLists = new ArrayList<>();

    public void addStudent(Student student){
        studentLists.add(student);
    }

    public void displayAllStudent(){
        for(Student p : studentLists){
            System.out.println(p.getStudentID());
            System.out.println(p.getStudentName());
            System.out.println(p.getProgram());
        }
    }

    public void updateStudent(Student student){
        for(int i = 0; i < studentLists.size(); i++){
            if(studentLists.get(i).getStudentName().equals(student.getStudentName())){
                studentLists.set(i, student);
                break;
            }
        }
    }

    public void updateStudent(Student student){
        for(int i = 0; i < studentLists.size(); i++){
            if(studentLists.get(i).getStudentName().equals(student.getStudentName())){
                studentLists.remove(i);
                break;
            }
        }
    }

    public void removeCourse(Student course){
        for (int i = 0; i < studentLists.size(); i++){
            studentLists.remove(i);
        }
    }
}