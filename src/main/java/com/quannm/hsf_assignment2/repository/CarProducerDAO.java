package com.quannm.hsf_assignment2.repository;

import com.quannm.hsf_assignment2.entity.CarProducer;
import com.quannm.hsf_assignment2.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class CarProducerDAO {
    public List<CarProducer> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM CarProducer", CarProducer.class).list();
        }
    }

    public Optional<CarProducer> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(CarProducer.class, id));
        }
    }

    public void save(CarProducer producer) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(producer); // merge handles both save and update
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void deleteById(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            CarProducer producer = session.get(CarProducer.class, id);
            if (producer != null) {
                session.remove(producer);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            // Re-throw the exception to be handled by the service layer
            throw new RuntimeException("Cannot delete producer: " + e.getMessage(), e);
        }
    }

}