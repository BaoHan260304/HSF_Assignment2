package com.quannm.hsf_assignment2.repository;

import com.quannm.hsf_assignment2.entity.Account;
import com.quannm.hsf_assignment2.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AccountDAO {

    public void save(Account account) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(account);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}