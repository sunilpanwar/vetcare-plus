package com.chemist.service;

import com.chemist.model.Vaccination;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for Vaccination operations
 */
public interface VaccinationService {

    /**
     * Get all vaccinations
     */
    List<Vaccination> getAllVaccinations();

    /**
     * Get vaccination by ID
     */
    Optional<Vaccination> getVaccinationById(Long id);

    /**
     * Save a new vaccination or update existing one
     */
    Vaccination saveVaccination(Vaccination vaccination);

    /**
     * Delete vaccination by ID
     */
    void deleteVaccination(Long id);

    /**
     * Search vaccinations by pet name
     */
    List<Vaccination> searchByPetName(String petName);

    /**
     * Search vaccinations by owner name
     */
    List<Vaccination> searchByOwnerName(String ownerName);

    /**
     * Get vaccinations by pet type
     */
    List<Vaccination> getVaccinationsByPetType(String petType);

    /**
     * Get vaccinations by vaccine type
     */
    List<Vaccination> getVaccinationsByVaccineType(String vaccineType);

    /**
     * Get overdue vaccinations
     */
    List<Vaccination> getOverdueVaccinations();

    /**
     * Get vaccinations due soon (within 30 days)
     */
    List<Vaccination> getVaccinationsDueSoon();

    /**
     * Get all vaccinations ordered by vaccination date (newest first)
     */
    List<Vaccination> getAllVaccinationsOrderedByDate();

    /**
     * Get all vaccinations ordered by next due date
     */
    List<Vaccination> getAllVaccinationsOrderedByDueDate();

    /**
     * Get count of overdue vaccinations
     */
    long getOverdueCount();

    /**
     * Get count of vaccinations due soon
     */
    long getDueSoonCount();

    /**
     * Get total count of vaccinations
     */
    long getTotalCount();
}