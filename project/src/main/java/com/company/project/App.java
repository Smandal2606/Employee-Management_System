package com.company.project;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 * Hello world!
 */
public class App {
	 static SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	 
	 static  Scanner sc = new Scanner(System.in);
	 
	 
	 public static void main(String[] args) {
	
     
      while(true) {
    	  System.out.println("Employee Management System");
    	  System.out.println("1. Add Employee");
    	  System.out.println("2. View Employee");
    	  System.out.println("3. Update Employee");
    	  System.out.println("4. Delete Employee");
    	  System.out.println("5. Exit");
    	  
    	  System.out.println("Enter your choice");
    	  int choice = sc.nextInt();
    	  
    	  switch(choice) {
    	  case 1 -> addEmployee();
    	  case 2 -> viewEmployee();
    	  case 3 -> updateEmployee();
    	  case 4 -> deleteEmployee();
    	  case 5 -> {
    		  System.out.println("Existing program");
    		  factory.close();
    		  return;
    	  } 
    	  default ->System.out.println("Invalid choice. Please try again......");
    	  
    	  }
      }
      
    }
    public static void addEmployee() {
    	 Session session = factory.openSession();
         Transaction transaction = session.beginTransaction();
         
         Employee emp = new Employee();
         System.out.println("Enter Name: ");
         emp.setName(sc.next());
         
         System.out.println("Enter salary");
         emp.setSalary(sc.nextInt());
         
         System.out.println("Enter designation");
         emp.setDesignation(sc.next());
         
         System.out.println("Enter department");
         emp.setDepartment(sc.next());
         
         session.persist(emp);
         transaction.commit();
         session.close();
         
  
         
         System.out.println("Employee updated successfully with ID: " + emp.getId());
    }
    
    
    public static void viewEmployee() {
    	Session session = factory.openSession();
    	System.out.println("Enter Employee ID: ");
    	int id = sc.nextInt();
    	Employee emp = session.get(Employee.class, id);
    	session.close();
    	
    	if(emp != null) {
    		System.out.println("Employee Details");
    		System.out.println("ID: " + emp.getId());
    		System.out.println("Name: " + emp.getName());
    		System.out.println("Salary: " + emp.getSalary());
    		System.out.println("Designation: " + emp.getDesignation());
    		System.out.println("Department: " + emp.getDepartment());
    	} else {
    		System.out.println("Employee Not Found");
    	}
    	
    }
    
    public static void updateEmployee() {
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	
    	System.out.println("Enter Employee ID");
    	int id = sc.nextInt();
    	Employee emp = session.get(Employee.class, id);
    	
    	if(emp != null) {
    		System.out.println("Enter new Salary: ");
    		emp.setSalary(sc.nextInt());
    		System.out.println("Enter new Department: ");
    		emp.setDepartment(sc.next());
    		session.update(emp);
    		transaction.commit();
    		System.out.println("Employee Update Successfully");
    	} else {
    		System.out.println("Employee Not Found");
    	}
    	session.close();
    	
    }
    
    public static void deleteEmployee() {
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	
    	System.out.println("Enter Employee ID: ");
    	int id = sc.nextInt();
    	Employee emp = session.get(Employee.class, id);
    	if(emp != null) {
    		session.remove(emp);
    		transaction.commit();
    		System.out.println("Employee Delete Successfully ");
    	} else {
    		System.out.println("Employee Not found");
    	}
    	session.close();
    	
    }
}
