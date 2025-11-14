package com.tripplanner.dao;

import com.tripplanner.models.Transportation;
import com.tripplanner.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class TransportationDAO {

    public void save(Transportation t) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(t);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }


    public Transportation findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Transportation.class, id);
        }
    }

    public List<Transportation> findByTripId(Long tripId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Transportation> query = session.createQuery("FROM Transportation WHERE trip.id = :tid", Transportation.class);
            query.setParameter("tid", tripId);
            return query.list();
        }
    }

    public void update(Transportation t) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(t);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }
    public List<Transportation> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Transportation", Transportation.class).list();
        }
    }

    public void delete(Transportation t) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.remove(t);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }
}
