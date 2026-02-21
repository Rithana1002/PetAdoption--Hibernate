package com.pet.adoption.dao;

import com.pet.adoption.bean.Pet;
import com.pet.adoption.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class PetDAO {

    public Pet findPet(String petID) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Pet pet = session.get(Pet.class, petID);
        session.close();
        return pet;
    }

    public List<Pet> viewAllPets() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Pet> list = session.createQuery("from Pet", Pet.class).list();
        session.close();
        return list;
    }

    public void saveOrUpdate(Pet pet) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.saveOrUpdate(pet);
        tx.commit();
        session.close();
    }

    public void delete(Pet pet) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(pet);
        tx.commit();
        session.close();
    }
}