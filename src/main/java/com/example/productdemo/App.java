package com.example.productdemo;

public class App {
    public static void main(String[] args) {
        
        ProductDAO productDao = new ProductDAO();

        Product savedProduct = productDao.getProductById(1);
        if (savedProduct != null) {
            System.out.println("--- Database Record Found ---");
            System.out.println("Product ID: " + savedProduct.getId());
            System.out.println("Product Name: " + savedProduct.getName());
            System.out.println("Product Price: $" + savedProduct.getPrice());
            System.out.println("-----------------------------");
        } else {
            System.out.println("No product found with ID 1.");
        }
        
        HibernateUtil.shutdown();
    }
}
