package com.pet.adoption.dao;

import com.pet.adoption.bean.Adoption;
import com.pet.adoption.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AdoptionDAO {

    public void save(Adoption adoption) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(adoption);
        tx.commit();
        session.close();
    }

    public void cancel(int adoptionID) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Adoption adoption = session.get(Adoption.class, adoptionID);
        if (adoption != null) {
            adoption.setStatus("CANCELLED");
            session.update(adoption);
        }

        tx.commit();
        session.close();
    }
}