package com.tamal;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Alien a1 = new Alien();
        a1.setId(104);
        a1.setName("Satish");
        a1.setTech("AI");

        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");
        config.addAnnotatedClass(Alien.class);

        SessionFactory factory = config.buildSessionFactory();

        Session session = factory.openSession();

//        Transaction transaction = session.beginTransaction();
//        session.persist(a1);
//        transaction.commit();

//        Alien alien = (Alien) session.find(Alien.class, 102);
//        System.out.println(alien);


//        Transaction transaction = session.beginTransaction();
//        session.merge(a1);
//        transaction.commit();
//        session.close();
//        factory.close();



        Transaction transaction = session.beginTransaction();
        session.remove(a1);
        transaction.commit();
        session.close();
        factory.close();



    }
}
