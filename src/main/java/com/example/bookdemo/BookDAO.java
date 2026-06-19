package com.example.bookdemo;

import com.example.productdemo.HibernateUtil; 
import org.hibernate.Session;
import org.hibernate.Transaction;

public class BookDAO {

    public void saveBook(Book book) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(book);
            tx.commit();
            System.out.println("Book saved successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Book getBookById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Book.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateBook(Book book) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(book); 
            tx.commit();
            System.out.println("Book details updated successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
