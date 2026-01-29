package com.kodnest.firsthibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter name,gender and salary of EEmployee");
        Employee emp=new Employee(scan.next(),scan.next(),scan.nextInt());
        
        //Hibernate Steps
        
//        Configuration conf=new Configuration();
//        conf.configure("hibernate.cfg.xml");
        
        //Step-1 Loading the configuration
        Configuration conf=new Configuration().configure("hibernate.cfg.xml");
        
        //Step-2 //Bulid session
        SessionFactory factory=conf.buildSessionFactory();
        
        //Step-3 
        Session session=factory.openSession();
        
        //Step-4
        Transaction transaction =session.beginTransaction();
        
        //Step-5
        session.persist(emp);
        //session.save(emp);
        
        //Step-6
        transaction.commit();
        
        //Step-7
        session.close();
        factory.close();
        
    }
}
