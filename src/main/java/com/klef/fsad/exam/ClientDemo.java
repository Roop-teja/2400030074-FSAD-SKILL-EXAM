package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration()
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Ticket t1 = new Ticket(
                "Login Issue",
                new Date(),
                "Open",
                "Unable to login to system"
        );

        session.save(t1);

        System.out.println("Record Inserted");

        tx.commit();

        Transaction tx2 = session.beginTransaction();

        Query q = session.createQuery(
                "update Ticket set name=?1, status=?2 where id=?3"
        );

        q.setParameter(1, "Payment Issue");
        q.setParameter(2, "Resolved");
        q.setParameter(3, 1);

        int rows = q.executeUpdate();

        System.out.println(rows + " Record Updated");

        tx2.commit();

        session.close();
        sf.close();
    }
}