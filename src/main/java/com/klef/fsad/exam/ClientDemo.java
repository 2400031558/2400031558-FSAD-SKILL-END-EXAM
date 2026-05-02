package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        insertMovie();
        updateMovieUsingHQL(1, "Updated Movie", "Released");
    }

    // I. Insert Record
    public static void insertMovie() 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Movie m = new Movie("Inception", new Date(), "Upcoming", "Sci-Fi");

        session.save(m);

        tx.commit();
        session.close();

        System.out.println("Movie Inserted Successfully");
    }

    // II. Update using HQL with positional parameters
    public static void updateMovieUsingHQL(int id, String name, String status) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        String hql = "update Movie set name = ?1, status = ?2 where id = ?3";

        Query query = session.createQuery(hql);
        query.setParameter(1, name);
        query.setParameter(2, status);
        query.setParameter(3, id);

        int result = query.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("Rows Updated: " + result);
    }
}