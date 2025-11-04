package com.quannm.hsf_assignment2.repository;

import com.quannm.hsf_assignment2.entity.CarRental;
import com.quannm.hsf_assignment2.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class CarRentalDAO {

    public void save(CarRental rental) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(rental); // Use merge to handle both new and detached entities
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public List<CarRental> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM CarRental", CarRental.class).list();
        }
    }

    public Optional<CarRental> findById(CarRental.CarRentalId id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(CarRental.class, id));
        }
    }

    public List<CarRental> findByCustomerId(Long customerId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM CarRental cr WHERE cr.customer.id = :customerId", CarRental.class)
                    .setParameter("customerId", customerId)
                    .list();
        }
    }

    public List<CarRental> findByDateRange(LocalDate startDate, LocalDate endDate) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM CarRental cr WHERE cr.pickupDate BETWEEN :startDate AND :endDate ORDER BY cr.pickupDate DESC", CarRental.class)
                    .setParameter("startDate", startDate)
                    .setParameter("endDate", endDate)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}