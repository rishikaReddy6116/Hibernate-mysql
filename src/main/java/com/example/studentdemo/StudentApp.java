package com.example.studentdemo;

import com.example.productdemo.HibernateUtil;

public class StudentApp {
    public static void main(String[] args) {
        
        StudentDAO studentDao = new StudentDAO();

        Student newStudent = new Student("Alice Smith", "alice@example.com", "Computer Science", 21);

        studentDao.save(newStudent);
        
        Student savedStudent = studentDao.getStudentById(1);
        
        if (savedStudent != null) {
            System.out.println("\n--- Student Database Record ---");
            System.out.println("ID: " + savedStudent.getStudentId());
            System.out.println("Name: " + savedStudent.getStudentName());
            System.out.println("Email: " + savedStudent.getEmail());
            System.out.println("Age: "+savedStudent.getAge());
            System.out.println("--------------------------------\n");
        }

        HibernateUtil.shutdown();
    }
}
