package com.pet.adoption.service;

import com.pet.adoption.bean.Adoption;
import com.pet.adoption.bean.Pet;
import com.pet.adoption.dao.AdoptionDAO;
import com.pet.adoption.dao.PetDAO;

import jakarta.xml.bind.ValidationException;

import java.util.Date;
import java.util.List;

public class AdoptionService {

    private PetDAO petDAO;
    private AdoptionDAO adoptionDAO;

    public AdoptionService() {
        petDAO = new PetDAO();
        adoptionDAO = new AdoptionDAO();
    }

   
    public List<Pet> viewAllPets() {
        return petDAO.viewAllPets();
    }

   
    public boolean adoptPet(String petID,
                            String adopterName,
                            String adopterContact,
                            Date adoptionDate)
            throws ValidationException {

        if (petID == null || petID.trim().isEmpty() ||
            adopterName == null || adopterName.trim().isEmpty() ||
            adopterContact == null || adopterContact.trim().isEmpty() ||
            adoptionDate == null) {

            throw new ValidationException("Invalid adoption details");
        }

       
        Pet pet = petDAO.findPet(petID);

        if (pet == null) {
            System.out.println("Pet not found.");
            return false;
        }

        
        if ("NO".equalsIgnoreCase(pet.getAvailable())) {
            System.out.println("Pet is not available for adoption.");
            return false;
        }

       
        if ("NeedsTreatment".equalsIgnoreCase(pet.getMedicalStatus()) ||
            "UnderObservation".equalsIgnoreCase(pet.getMedicalStatus())) {

            System.out.println("Pet cannot be adopted due to medical condition.");
            return false;
        }



        Adoption adoption = new Adoption();
        adoption.setPet(pet);
        adoption.setAdopterName(adopterName);
        adoption.setAdopterContact(adopterContact);
        adoption.setAdoptionDate(adoptionDate);
        adoption.setStatus("ADOPTED");

        adoptionDAO.save(adoption);

       
        pet.setAvailable("NO");
        petDAO.saveOrUpdate(pet);

        System.out.println("Pet adopted successfully!");
        return true;
    }

   
    public boolean cancelAdoption(int adoptionID, String petID)
            throws ValidationException {

        if (adoptionID <= 0) {
            throw new ValidationException("Invalid adoption ID");
        }

        adoptionDAO.cancel(adoptionID);

        if (petID != null) {
            Pet pet = petDAO.findPet(petID);
            if (pet != null) {
                pet.setAvailable("YES");
                petDAO.saveOrUpdate(pet);
            }
        }

        System.out.println("Adoption cancelled successfully!");
        return true;
    }
}