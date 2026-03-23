package com.chemist.service;

import com.chemist.dto.MedicineDTO;
import com.chemist.model.Medicine;
import com.chemist.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of MedicineService interface.
 * Provides business logic for medicine inventory management.
 */
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;

    @Override
    public Medicine saveMedicine(MedicineDTO medicineDTO) {
        log.info("Saving new medicine with barcode: {}", medicineDTO.getBarcode());

        // Validate barcode uniqueness
        if (medicineRepository.existsByBarcode(medicineDTO.getBarcode())) {
            log.error("Barcode already exists: {}", medicineDTO.getBarcode());
            throw new IllegalArgumentException("Barcode already exists: " + medicineDTO.getBarcode());
        }

        // Validate dates
        validateDates(medicineDTO.getManufacturingDate(), medicineDTO.getExpiryDate());

        // Validate prices
        validatePrices(medicineDTO.getBuyingPrice(), medicineDTO.getSellingPrice(), medicineDTO.getMrp());

        Medicine medicine = medicineDTO.toEntity();
        medicine.setIsActive(true);

        Medicine savedMedicine = medicineRepository.save(medicine);
        log.info("Medicine saved successfully with ID: {}", savedMedicine.getId());

        return savedMedicine;
    }

    @Override
    public Medicine updateMedicine(Long id, MedicineDTO medicineDTO) {
        log.info("Updating medicine with ID: {}", id);

        Medicine existingMedicine = medicineRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Medicine not found with ID: {}", id);
                    return new IllegalArgumentException("Medicine not found with ID: " + id);
                });

        // Validate barcode uniqueness (excluding current medicine)
        if (!existingMedicine.getBarcode().equals(medicineDTO.getBarcode()) &&
                medicineRepository.existsByBarcode(medicineDTO.getBarcode())) {
            log.error("Barcode already exists: {}", medicineDTO.getBarcode());
            throw new IllegalArgumentException("Barcode already exists: " + medicineDTO.getBarcode());
        }

        // Validate dates
        validateDates(medicineDTO.getManufacturingDate(), medicineDTO.getExpiryDate());

        // Validate prices
        validatePrices(medicineDTO.getBuyingPrice(), medicineDTO.getSellingPrice(), medicineDTO.getMrp());

        medicineDTO.updateEntity(existingMedicine);

        Medicine updatedMedicine = medicineRepository.save(existingMedicine);
        log.info("Medicine updated successfully with ID: {}", updatedMedicine.getId());

        return updatedMedicine;
    }

    @Override
    public void deleteMedicine(Long id) {
        log.info("Deleting medicine with ID: {}", id);

        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Medicine not found with ID: {}", id);
                    return new IllegalArgumentException("Medicine not found with ID: " + id);
                });

        // Soft delete
        medicine.setIsActive(false);
        medicineRepository.save(medicine);

        log.info("Medicine soft deleted successfully with ID: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Medicine> findById(Long id) {
        log.debug("Finding medicine by ID: {}", id);
        return medicineRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Medicine> findByBarcode(String barcode) {
        log.debug("Finding medicine by barcode: {}", barcode);
        return medicineRepository.findByBarcode(barcode);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicine> findAll() {
        log.debug("Finding all active medicines");
        return medicineRepository.findByIsActiveTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicine> searchByName(String name) {
        log.debug("Searching medicines by name: {}", name);
        return medicineRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicine> findExpiredMedicines() {
        log.debug("Finding expired medicines");
        return medicineRepository.findExpiredMedicines();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicine> findMedicinesExpiringSoon(int days) {
        log.debug("Finding medicines expiring within {} days", days);
        return medicineRepository.findMedicinesExpiringSoon(days);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicine> findLowStockMedicines(Integer threshold) {
        log.debug("Finding medicines with stock below: {}", threshold);
        return medicineRepository.findByQuantityLessThanAndIsActiveTrue(threshold);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicine> findOutOfStockMedicines() {
        log.debug("Finding out of stock medicines");
        return medicineRepository.findOutOfStockMedicines();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicine> findByCategory(String category) {
        log.debug("Finding medicines by category: {}", category);
        return medicineRepository.findByCategoryAndIsActiveTrue(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicine> findByManufacturer(String manufacturer) {
        log.debug("Finding medicines by manufacturer: {}", manufacturer);
        return medicineRepository.findByManufacturerContainingIgnoreCaseAndIsActiveTrue(manufacturer);
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalMedicineCount() {
        log.debug("Getting total medicine count");
        return medicineRepository.countByIsActiveTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public long getLowStockCount(Integer threshold) {
        log.debug("Getting low stock count with threshold: {}", threshold);
        return medicineRepository.countByQuantityLessThanAndIsActiveTrue(threshold);
    }

    @Override
    @Transactional(readOnly = true)
    public long getExpiredMedicineCount() {
        log.debug("Getting expired medicine count");
        return medicineRepository.countExpiredMedicines();
    }

    /**
     * Validate manufacturing and expiry dates
     */
    private void validateDates(LocalDate manufacturingDate, LocalDate expiryDate) {
        if (expiryDate == null) {
            throw new IllegalArgumentException("Expiry date is required");
        }

        if (expiryDate.isBefore(LocalDate.now())) {
            log.warn("Expiry date is in the past: {}", expiryDate);
            // Allow saving but log warning
        }

        if (manufacturingDate != null && expiryDate.isBefore(manufacturingDate)) {
            log.error("Expiry date {} is before manufacturing date {}", expiryDate, manufacturingDate);
            throw new IllegalArgumentException("Expiry date must be after manufacturing date");
        }
    }

    /**
     * Validate prices
     */
    private void validatePrices(java.math.BigDecimal buyingPrice, java.math.BigDecimal sellingPrice, java.math.BigDecimal mrp) {
        if (buyingPrice == null || sellingPrice == null || mrp == null) {
            throw new IllegalArgumentException("All prices (buying, selling, MRP) are required");
        }

        if (buyingPrice.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Buying price must be greater than 0");
        }

        if (sellingPrice.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Selling price must be greater than 0");
        }

        if (mrp.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("MRP must be greater than 0");
        }

        // Warning if selling price is less than buying price
        if (sellingPrice.compareTo(buyingPrice) < 0) {
            log.warn("Selling price {} is less than buying price {}", sellingPrice, buyingPrice);
        }

        // Warning if selling price is greater than MRP
        if (sellingPrice.compareTo(mrp) > 0) {
            log.warn("Selling price {} is greater than MRP {}", sellingPrice, mrp);
        }
    }
}