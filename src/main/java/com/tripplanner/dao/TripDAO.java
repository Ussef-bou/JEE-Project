package com.tripplanner.dao;

import com.tripplanner.models.Trip;
import com.tripplanner.utils.HibernateUtil;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class TripDAO {

    public Trip findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Trip trip = session.get(Trip.class, id);

        if (trip != null) {
            // ⚡ Force le chargement de toutes les relations avant fermeture
            Hibernate.initialize(trip.getActivities());
            Hibernate.initialize(trip.getAccommodations());
            Hibernate.initialize(trip.getEvents());
            Hibernate.initialize(trip.getTransportations());
            Hibernate.initialize(trip.getDestinations());
        }

        session.close();
        return trip;
    }

    public List<Trip> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Trip> trips = session.createQuery("from Trip", Trip.class).list();
        session.close();
        return trips;
    }

    public void save(Trip trip) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(trip);
        tx.commit();
        session.close();
    }

    public void update(Trip trip) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.merge(trip);
        tx.commit();
        session.close();
    }

    public void delete(Trip trip) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.remove(trip);
        tx.commit();
        session.close();
    }

    public List<Trip> findByUser(Object user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Trip> trips = session.createQuery("FROM Trip t WHERE t.user = :user", Trip.class)
                .setParameter("user", user)
                .list();
        session.close();
        return trips;
    }
}
