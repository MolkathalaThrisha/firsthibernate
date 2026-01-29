package com.kodnest.secondhibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter customername, customermail, customerphone, accountnumber, password, amount");

        Bankuser bank = new Bankuser(
                sc.next(),        // customername
                sc.next(),        // customermail
                sc.nextLong(),    // customerphone ✅
                sc.nextLong(),    // accountnumber ✅
                sc.next(),        // password ✅
                sc.nextInt()      // amount
        );

        Configuration conf = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = conf.buildSessionFactory();
        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(bank);
        transaction.commit();

        session.close();
        factory.close();
        sc.close();
    }
}
