package com.chemist.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * Entity representing a pet vaccination record
 */
@Entity
@Table(name = "vaccinations")
public class Vaccination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Pet name is required")
    @Column(nullable = false)
    private String petName;

    @NotBlank(message = "Pet type is required")
    @Column(nullable = false)
    private String petType; // Dog, Cat, Bird, etc.

    @NotBlank(message = "Owner name is required")
    @Column(nullable = false)
    private String ownerName;

    @Column
    private String ownerContact;

    @NotBlank(message = "Vaccine name is required")
    @Column(nullable = false)
    private String vaccineName;

    @NotBlank(message = "Vaccine type is required")
    @Column(nullable = false)
    private String vaccineType; // Rabies, Distemper, Parvovirus, etc.

    @NotNull(message = "Vaccination date is required")
    @Column(nullable = false)
    private LocalDate vaccinationDate;

    @NotNull(message = "Next due date is required")
    @Column(nullable = false)
    private LocalDate nextDueDate;

    @Column
    private String batchNumber;

    @Column
    private String veterinarianName;

    @Column(length = 1000)
    private String notes;

    @Column
    private Double cost;

    @Column(nullable = false)
    private LocalDate createdDate;

    @Column
    private LocalDate updatedDate;

    // Constructors
    public Vaccination() {
        this.createdDate = LocalDate.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public String getPetType() {
        return petType;
    }

    public void setPetType(String petType) {
        this.petType = petType;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerContact() {
        return ownerContact;
    }

    public void setOwnerContact(String ownerContact) {
        this.ownerContact = ownerContact;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    public String getVaccineType() {
        return vaccineType;
    }

    public void setVaccineType(String vaccineType) {
        this.vaccineType = vaccineType;
    }

    public LocalDate getVaccinationDate() {
        return vaccinationDate;
    }

    public void setVaccinationDate(LocalDate vaccinationDate) {
        this.vaccinationDate = vaccinationDate;
    }

    public LocalDate getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(LocalDate nextDueDate) {
        this.nextDueDate = nextDueDate;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getVeterinarianName() {
        return veterinarianName;
    }

    public void setVeterinarianName(String veterinarianName) {
        this.veterinarianName = veterinarianName;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDate updatedDate) {
        this.updatedDate = updatedDate;
    }

    // Helper methods
    public boolean isDueForNextVaccination() {
        return LocalDate.now().isAfter(nextDueDate) || LocalDate.now().isEqual(nextDueDate);
    }

    public boolean isDueSoon() {
        LocalDate thirtyDaysFromNow = LocalDate.now().plusDays(30);
        return nextDueDate.isBefore(thirtyDaysFromNow) && !isDueForNextVaccination();
    }

    public String getVaccinationStatus() {
        if (isDueForNextVaccination()) {
            return "Overdue";
        } else if (isDueSoon()) {
            return "Due Soon";
        } else {
            return "Up to Date";
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedDate = LocalDate.now();
    }
}