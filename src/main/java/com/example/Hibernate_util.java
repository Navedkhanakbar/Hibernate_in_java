package com.example;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Hibernate_util {


    private static final SessionFactory sessionFactory = buildsessionFactory();



    private static SessionFactory buildsessionFactory() {
        try {

            return new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        }
        catch (Throwable ex) {

            throw new ExceptionInInitializerError(ex);

        }
    }


    public static SessionFactory GetSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        GetSessionFactory().close();
    }



}
