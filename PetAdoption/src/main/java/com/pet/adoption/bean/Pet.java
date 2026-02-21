package com.pet.adoption.bean;

import jakarta.persistence.*;

@Entity
@Table(name = "PET_TBL")
public class Pet {

    @Id
    @Column(name = "PET_ID")
    private String petID;

    @Column(name = "NAME")
    private String name;

    @Column(name = "SPECIES")
    private String species;

    @Column(name = "BREED")
    private String breed;

    @Column(name = "AGE")
    private int age;

    @Column(name = "MEDICAL_STATUS")
    private String medicalStatus;

    @Column(name = "AVAILABLE")
    private String available;

	public String getPetID() {
		return petID;
	}

	public void setPetID(String petID) {
		this.petID = petID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpecies() {
		return species;
	}

	public void setSpecies(String species) {
		this.species = species;
	}

	public String getBreed() {
		return breed;
	}

	public void setBreed(String breed) {
		this.breed = breed;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getMedicalStatus() {
		return medicalStatus;
	}

	public void setMedicalStatus(String medicalStatus) {
		this.medicalStatus = medicalStatus;
	}

	public String getAvailable() {
		return available;
	}

	public void setAvailable(String available) {
		this.available = available;
	}

    // getters & setters
}