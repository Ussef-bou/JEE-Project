package com.tripplanner.dao;

import com.tripplanner.models.Stade;
import com.tripplanner.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class StadeDAO {

    public void save(Stade stade) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(stade);
            tx.commit();
        }
    }

    public List<Stade> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Stade", Stade.class).list();
        }
    }

    public Stade findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Stade.class, id);
        }
    }

    public void update(Stade stade) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(stade);
            tx.commit();
        }
    }

    public void delete(Stade stade) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.remove(stade);
            tx.commit();
        }
    }
}
