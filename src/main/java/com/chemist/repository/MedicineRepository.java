package com.chemist.repository;

import com.chemist.model.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Medicine entity.
 * Provides CRUD operations and custom query methods for medicine data access.
 */
@Repository
public interface MedicineRepository extends JpaRepository<Medicine, Long> {

    /**
     * Find medicine by barcode
     * @param barcode the barcode to search for
     * @return Optional containing the medicine if found
     */
    Optional<Medicine> findByBarcode(String barcode);

    /**
     * Find medicines by name (case-insensitive partial match)
     * @param name the name to search for
     * @return list of medicines matching the name
     */
    List<Medicine> findByNameContainingIgnoreCase(String name);

    /**
     * Find all active medicines
     * @return list of active medicines
     */
    List<Medicine> findByIsActiveTrue();

    /**
     * Find medicines expiring before a specific date
     * @param date the date to check against
     * @return list of medicines expiring before the date
     */
    List<Medicine> findByExpiryDateBeforeAndIsActiveTrue(LocalDate date);

    /**
     * Find medicines with quantity less than threshold
     * @param quantity the threshold quantity
     * @return list of medicines with low stock
     */
    List<Medicine> findByQuantityLessThanAndIsActiveTrue(Integer quantity);

    /**
     * Find medicines by category
     * @param category the category to search for
     * @return list of medicines in the category
     */
    List<Medicine> findByCategoryAndIsActiveTrue(String category);

    /**
     * Find medicines by manufacturer
     * @param manufacturer the manufacturer to search for
     * @return list of medicines from the manufacturer
     */
    List<Medicine> findByManufacturerContainingIgnoreCaseAndIsActiveTrue(String manufacturer);

    /**
     * Find expired medicines (expiry date before today)
     * @return list of expired medicines
     */
    @Query("SELECT m FROM Medicine m WHERE m.expiryDate < CURRENT_DATE AND m.isActive = true")
    List<Medicine> findExpiredMedicines();

    /**
     * Find medicines expiring within specified days
     * @param days number of days to check
     * @return list of medicines expiring soon
     */
    @Query(value = "SELECT * FROM medicine WHERE expiry_date BETWEEN CURRENT_DATE AND DATEADD('DAY', :days, CURRENT_DATE) AND is_active = true", nativeQuery = true)
    List<Medicine> findMedicinesExpiringSoon(@Param("days") int days);

    /**
     * Find out of stock medicines
     * @return list of medicines with zero quantity
     */
    @Query("SELECT m FROM Medicine m WHERE m.quantity = 0 AND m.isActive = true")
    List<Medicine> findOutOfStockMedicines();

    /**
     * Count total active medicines
     * @return count of active medicines
     */
    long countByIsActiveTrue();

    /**
     * Count medicines with low stock
     * @param threshold the stock threshold
     * @return count of low stock medicines
     */
    long countByQuantityLessThanAndIsActiveTrue(Integer threshold);

    /**
     * Count expired medicines
     * @return count of expired medicines
     */
    @Query("SELECT COUNT(m) FROM Medicine m WHERE m.expiryDate < CURRENT_DATE AND m.isActive = true")
    long countExpiredMedicines();

    /**
     * Check if barcode exists (excluding specific ID for updates)
     * @param barcode the barcode to check
     * @param id the ID to exclude
     * @return true if barcode exists for another medicine
     */
    @Query("SELECT CASE WHEN COUNT(m) > 0 THEN true ELSE false END FROM Medicine m WHERE m.barcode = :barcode AND m.id != :id")
    boolean existsByBarcodeAndIdNot(@Param("barcode") String barcode, @Param("id") Long id);

    /**
     * Check if barcode exists
     * @param barcode the barcode to check
     * @return true if barcode exists
     */
    boolean existsByBarcode(String barcode);
}