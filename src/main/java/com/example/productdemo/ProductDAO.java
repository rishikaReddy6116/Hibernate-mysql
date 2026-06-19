package com.example.productdemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import java.util.List;

public class ProductDAO {

    private SessionFactory sessionFactory;
    public ProductDAO() {
    	sessionFactory = HibernateUtil.getSessionFactory();
    }
    private Session getSession() {
    	return sessionFactory.openSession();
    }
    
    public Product getProductById(int id) {
        Session session = getSession();
        Product product = session.get(Product.class, id);
        session.close();
        return product;
    }

    public void save(Product p) {
    	Session session = getSession();
    	Transaction tx = session.beginTransaction();
    	session.persist(p);
    	tx.commit();
    	session.close();
    	
    }
}
