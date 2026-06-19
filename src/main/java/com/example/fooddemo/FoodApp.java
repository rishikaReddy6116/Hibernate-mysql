package com.example.fooddemo;

import com.example.productdemo.HibernateUtil;

public class FoodApp {
    public static void main(String[] args) {
        
        OrderDAO dao = new OrderDAO();

        System.out.println("--- Placing Order ---");
        Order myOrder = new Order("Rishika", "Cheese Pizza", 2, 29.98, "2026-06-19", "Preparing");
        dao.saveOrder(myOrder);

        System.out.println("\n--- Checking Order Details ---");
        Order fetchedOrder = dao.getOrderById(1);
        if (fetchedOrder != null) {
            System.out.println("Customer: " + fetchedOrder.getCustomerName());
            System.out.println("Item: " + fetchedOrder.getFoodItem());
            System.out.println("Current Status: " + fetchedOrder.getOrderStatus());
            
            System.out.println("\n--- Dispatching Order ---");
            fetchedOrder.setOrderStatus("Out for Delivery");
            dao.updateOrder(fetchedOrder);
        }

        HibernateUtil.shutdown();
    }
}
