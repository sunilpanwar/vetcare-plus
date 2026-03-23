package com.chemist.service;

import com.chemist.dto.MedicineDTO;
import com.chemist.model.Medicine;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for Medicine business logic.
 * Defines operations for managing medicine inventory.
 */
public interface MedicineService {

    /**
     * Save a new medicine
     * @param medicineDTO the medicine data to save
     * @return saved medicine
     * @throws IllegalArgumentException if barcode already exists
     */
    Medicine saveMedicine(MedicineDTO medicineDTO);

    /**
     * Update an existing medicine
     * @param id the medicine ID
     * @param medicineDTO the updated medicine data
     * @return updated medicine
     * @throws IllegalArgumentException if medicine not found or barcode conflict
     */
    Medicine updateMedicine(Long id, MedicineDTO medicineDTO);

    /**
     * Delete a medicine (soft delete)
     * @param id the medicine ID
     * @throws IllegalArgumentException if medicine not found
     */
    void deleteMedicine(Long id);

    /**
     * Find medicine by ID
     * @param id the medicine ID
     * @return Optional containing the medicine if found
     */
    Optional<Medicine> findById(Long id);

    /**
     * Find medicine by barcode
     * @param barcode the barcode to search for
     * @return Optional containing the medicine if found
     */
    Optional<Medicine> findByBarcode(String barcode);

    /**
     * Find all active medicines
     * @return list of all active medicines
     */
    List<Medicine> findAll();

    /**
     * Search medicines by name
     * @param name the name to search for
     * @return list of medicines matching the name
     */
    List<Medicine> searchByName(String name);

    /**
     * Find expired medicines
     * @return list of expired medicines
     */
    List<Medicine> findExpiredMedicines();

    /**
     * Find medicines expiring within specified days
     * @param days number of days
     * @return list of medicines expiring soon
     */
    List<Medicine> findMedicinesExpiringSoon(int days);

    /**
     * Find low stock medicines
     * @param threshold the stock threshold
     * @return list of medicines with stock below threshold
     */
    List<Medicine> findLowStockMedicines(Integer threshold);

    /**
     * Find out of stock medicines
     * @return list of medicines with zero quantity
     */
    List<Medicine> findOutOfStockMedicines();

    /**
     * Find medicines by category
     * @param category the category to search for
     * @return list of medicines in the category
     */
    List<Medicine> findByCategory(String category);

    /**
     * Find medicines by manufacturer
     * @param manufacturer the manufacturer to search for
     * @return list of medicines from the manufacturer
     */
    List<Medicine> findByManufacturer(String manufacturer);

    /**
     * Get total count of active medicines
     * @return count of active medicines
     */
    long getTotalMedicineCount();

    /**
     * Get count of low stock medicines
     * @param threshold the stock threshold
     * @return count of low stock medicines
     */
    long getLowStockCount(Integer threshold);

    /**
     * Get count of expired medicines
     * @return count of expired medicines
     */
    long getExpiredMedicineCount();
}