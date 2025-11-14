package com.tripplanner.dao;

import com.tripplanner.models.Destination;
import com.tripplanner.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class DestinationDAO {

    public void save(Destination destination) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(destination);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
    public List<Destination> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Destination", Destination.class).list();
        }
    }

    public Destination findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Destination.class, id);
        }
    }

    public List<Destination> findByTrip(Long tripId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Destination> query = session.createQuery("FROM Destination WHERE trip.id = :tid", Destination.class);
            query.setParameter("tid", tripId);
            return query.list();
        }
    }

    public void update(Destination destination) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(destination);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    public void delete(Destination destination) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.remove(destination);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }
}
