package com.tripplanner.dao;

import com.tripplanner.models.Activity;
import com.tripplanner.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ActivityDAO {

    public void save(Activity activity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(activity);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Activity findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Activity.class, id);
        }
    }
    public List<Activity> findByTripId(Long tripId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Activity a WHERE a.trip.id = :tripId";
            return session.createQuery(hql, Activity.class)
                    .setParameter("tripId", tripId)
                    .getResultList();
        }
    }


    public List<Activity> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Activity", Activity.class).list();
        }
    }

    public List<Activity> findByCategory(String category) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Activity> q = session.createQuery("FROM Activity WHERE category = :cat", Activity.class);
            q.setParameter("cat", category);
            return q.list();
        }
    }

    public void update(Activity activity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(activity);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    public void delete(Activity activity) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.remove(activity);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }
}
