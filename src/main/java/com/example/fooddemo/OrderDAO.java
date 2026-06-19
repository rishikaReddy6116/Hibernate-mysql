package com.example.fooddemo;

import com.example.productdemo.HibernateUtil; 
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OrderDAO {

    public void saveOrder(Order order) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(order);
            tx.commit();
            System.out.println("Order placed successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Order getOrderById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Order.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateOrder(Order order) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(order); 
            tx.commit();
            System.out.println("Order status updated successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteOrder(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Order order = session.get(Order.class, id);
            if (order != null) {
                session.remove(order); 
                tx.commit();
                System.out.println("Order cancelled and deleted!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
