package com.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class main_app {

    public static void main(String[] args) {

        Session sesssion = Hibernate_util.GetSessionFactory().openSession();
        Transaction tx = sesssion.beginTransaction();


        Student student = new Student("Al-fiya",22);

        // writes a sql query.
        sesssion.save(student);

        tx.commit();
        sesssion.close();

        Hibernate_util.shutdown();
        System.out.println("Student saved successfully");








    }


}
