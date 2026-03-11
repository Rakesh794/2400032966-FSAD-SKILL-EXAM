package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT using persistent object
        Ticketentity t = new Ticketentity(101,"Movie Ticket","2026-03-11","Booked","Hyderabad");
        session.save(t);

        tx.commit();
        System.out.println("Ticket Inserted Successfully");

        // HQL UPDATE using positional parameters
        Transaction tx2 = session.beginTransaction();

        String hql = "update Ticket set name=?1, status=?2 where id=?3";
        Query query = session.createQuery(hql);

        query.setParameter(1,"Bus Ticket");
        query.setParameter(2,"Confirmed");
        query.setParameter(3,101);

        int result = query.executeUpdate();

        tx2.commit();

        System.out.println(result + " Record Updated");

        session.close();
        sf.close();
    }
}
