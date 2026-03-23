package com.chemist.repository;

import com.chemist.model.Vaccination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for Vaccination entity
 */
@Repository
public interface VaccinationRepository extends JpaRepository<Vaccination, Long> {

    /**
     * Find vaccinations by pet name (case-insensitive)
     */
    List<Vaccination> findByPetNameContainingIgnoreCase(String petName);

    /**
     * Find vaccinations by owner name (case-insensitive)
     */
    List<Vaccination> findByOwnerNameContainingIgnoreCase(String ownerName);

    /**
     * Find vaccinations by pet type
     */
    List<Vaccination> findByPetType(String petType);

    /**
     * Find vaccinations by vaccine type
     */
    List<Vaccination> findByVaccineType(String vaccineType);

    /**
     * Find vaccinations that are overdue (next due date is in the past)
     */
    @Query("SELECT v FROM Vaccination v WHERE v.nextDueDate < CURRENT_DATE ORDER BY v.nextDueDate ASC")
    List<Vaccination> findOverdueVaccinations();

    /**
     * Find vaccinations due soon (within next 30 days)
     */
    @Query("SELECT v FROM Vaccination v WHERE v.nextDueDate >= CURRENT_DATE AND v.nextDueDate <= :dueDate ORDER BY v.nextDueDate ASC")
    List<Vaccination> findVaccinationsDueSoon(LocalDate dueDate);

    /**
     * Find vaccinations by owner contact
     */
    List<Vaccination> findByOwnerContact(String ownerContact);

    /**
     * Find all vaccinations ordered by vaccination date descending
     */
    List<Vaccination> findAllByOrderByVaccinationDateDesc();

    /**
     * Find all vaccinations ordered by next due date ascending
     */
    List<Vaccination> findAllByOrderByNextDueDateAsc();

    /**
     * Count overdue vaccinations
     */
    @Query("SELECT COUNT(v) FROM Vaccination v WHERE v.nextDueDate < CURRENT_DATE")
    long countOverdueVaccinations();

    /**
     * Count vaccinations due soon
     */
    @Query("SELECT COUNT(v) FROM Vaccination v WHERE v.nextDueDate >= CURRENT_DATE AND v.nextDueDate <= :dueDate")
    long countVaccinationsDueSoon(LocalDate dueDate);
}