package com.tripplanner.dao;

import com.tripplanner.models.Event;
import com.tripplanner.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EventDAO {

    public void save(Event event) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(event);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Event findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Event.class, id);
        }
    }

    public List<Event> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Event", Event.class).list();
        }
    }

    public List<Event> findByType(String type) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Event> query = session.createQuery("FROM Event e WHERE e.type = :t", Event.class);
            query.setParameter("t", type);
            return query.list();
        }
    }

    // --- Nouvelle méthode pour récupérer les événements par Trip ---
    public List<Event> findByTrip(Long tripId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Event e WHERE e.trip.id = :tid ORDER BY e.startTime";
            Query<Event> query = session.createQuery(hql, Event.class);
            query.setParameter("tid", tripId);
            return query.list();
        }
    }

    public void update(Event event) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(event);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    public void delete(Event event) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.remove(event);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }
}
