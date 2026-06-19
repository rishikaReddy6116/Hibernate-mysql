package com.example.bookdemo;

import com.example.productdemo.HibernateUtil;

public class LibraryApp {
    public static void main(String[] args) {
        
        BookDAO dao = new BookDAO();
        
        System.out.println("--- Adding New Book ---");
        Book newBook = new Book("The Java Handbook", "James Gosling", "Education", 49.99, 10);
        dao.saveBook(newBook);

        System.out.println("\n--- Fetching Book Details ---");
        Book fetchedBook = dao.getBookById(1);
        if (fetchedBook != null) {
            System.out.println("Title: " + fetchedBook.getTitle());
            System.out.println("Author: " + fetchedBook.getAuthor());
            System.out.println("Available Copies: " + fetchedBook.getAvailableCopies());
            
            System.out.println("\n--- Modifying Book Copies ---");
            fetchedBook.setAvailableCopies(9); 
            dao.updateBook(fetchedBook);
        }

        HibernateUtil.shutdown();
    }
}
