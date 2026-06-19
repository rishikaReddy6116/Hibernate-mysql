package com.example.employeedemo;

import com.example.productdemo.HibernateUtil;

public class EmployeeApp {
    public static void main(String[] args) {
        
        EmployeeDAO dao = new EmployeeDAO();

        System.out.println("--- Creating Employee ---");
        Employee john = new Employee("John Doe", "IT", 50000.00, "2026-06-19");
        dao.saveEmployee(john);

        System.out.println("\n--- Reading Employee ---");
        Employee fetchedEmp = dao.getEmployeeById(1);
        if (fetchedEmp != null) {
            System.out.println("Name: " + fetchedEmp.getEmployeeName());
            System.out.println("Salary: ₹" + fetchedEmp.getSalary());
            
            System.out.println("\n--- Updating Employee Salary ---");
            fetchedEmp.setSalary(65000.00);
            fetchedEmp.setDepartment("IT Management");
            dao.updateEmployee(fetchedEmp);
        }
        
//        System.out.println("\n--- Deleting Employee ---");
//        dao.deleteEmployee(1);
        

        HibernateUtil.shutdown();
    }
}
