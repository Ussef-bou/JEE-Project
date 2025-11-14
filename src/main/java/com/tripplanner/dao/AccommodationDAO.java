package com.tripplanner.dao;

import com.tripplanner.models.Accommodation;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.tripplanner.utils.HibernateUtil;

import java.util.List;

public class AccommodationDAO {

    public void save(Accommodation acc) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(acc);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }


    public Accommodation findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Accommodation.class, id);
        }
    }

    public List<Accommodation> findByTrip(Long tripId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM Accommodation a WHERE a.trip.id = :tripId", Accommodation.class)
                    .setParameter("tripId", tripId)
                    .list();
        }
    }
    public List<Accommodation> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Accommodation", Accommodation.class).list();
        }
    }

    public void update(Accommodation acc) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(acc);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void delete(Accommodation acc) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.delete(acc);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
