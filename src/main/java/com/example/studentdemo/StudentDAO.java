package com.example.studentdemo;

import com.example.productdemo.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class StudentDAO {

    private SessionFactory sessionFactory;

    public StudentDAO() {
        sessionFactory = com.example.productdemo.HibernateUtil.getSessionFactory();
    }

    private Session getSession() {
        return sessionFactory.openSession();
    }

    public void save(Student s) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        session.persist(s);
        tx.commit();
        session.close();
        System.out.println("Student saved successfully via StudentDAO!");
    }

    public Student getStudentById(int id) {
        Session session = getSession();
        Student student = session.get(Student.class, id);
        session.close();
        return student;
    }
}
