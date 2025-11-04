package com.quannm.hsf_assignment2.repository;

import com.quannm.hsf_assignment2.entity.Review;
import com.quannm.hsf_assignment2.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class ReviewDAO {

    public void save(Review review) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(review);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Optional<Review> findById(Review.ReviewId id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return Optional.ofNullable(session.get(Review.class, id));
        }
    }

    public List<Review> findByCarId(Long carId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Review r WHERE r.car.id = :carId", Review.class)
                    .setParameter("carId", carId)
                    .list();
        }
    }

    public List<Review> findByCustomerId(Long customerId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Review r WHERE r.customer.id = :customerId", Review.class)
                    .setParameter("customerId", customerId)
                    .list();
        }
    }

    public void deleteById(Review.ReviewId id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Review review = session.get(Review.class, id);
            if (review != null) {
                session.remove(review);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}