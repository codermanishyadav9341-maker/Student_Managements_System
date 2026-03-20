package Student_Managements_System;

import java.util.*;
public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();


//    Add Student;

    public void addStudent(Student student){
        students.add(student);
        System.out.println("Student added Successful");
    }

//     View all students;

    public void viewStudent(){
        if(students.isEmpty()){
            System.out.println("No Student Found");
            return;
        }

        for(Student s : students){
            s.display();
        }
    }

//     Search by Student;

    public Student searchStudent(int id){
        for(Student s : students){
            if(s.getId() == id){
                return s;
            }
        }
        return null;
    }


}
