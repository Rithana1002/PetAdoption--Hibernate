package com.pet.adoption.bean;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "ADOPTION_TBL")
public class Adoption {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "adoption_seq")
    @SequenceGenerator(
            name = "adoption_seq",
            sequenceName = "ADOPTION_SEQ2",
            allocationSize = 1
    )
    @Column(name = "ADOPTION_ID")
    private int adoptionID;

    @ManyToOne
    @JoinColumn(name = "PET_ID")
    private Pet pet;

    @Column(name = "ADOPTER_NAME")
    private String adopterName;

    @Column(name = "ADOPTER_CONTACT")
    private String adopterContact;

    @Temporal(TemporalType.DATE)
    @Column(name = "ADOPTION_DATE")
    private Date adoptionDate;

    @Column(name = "STATUS")
    private String status;

	public int getAdoptionID() {
		return adoptionID;
	}

	public void setAdoptionID(int adoptionID) {
		this.adoptionID = adoptionID;
	}

	public Pet getPet() {
		return pet;
	}

	public void setPet(Pet pet) {
		this.pet = pet;
	}

	public String getAdopterName() {
		return adopterName;
	}

	public void setAdopterName(String adopterName) {
		this.adopterName = adopterName;
	}

	public String getAdopterContact() {
		return adopterContact;
	}

	public void setAdopterContact(String adopterContact) {
		this.adopterContact = adopterContact;
	}

	public Date getAdoptionDate() {
		return adoptionDate;
	}

	public void setAdoptionDate(Date adoptionDate) {
		this.adoptionDate = adoptionDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

    // getters & setters
}