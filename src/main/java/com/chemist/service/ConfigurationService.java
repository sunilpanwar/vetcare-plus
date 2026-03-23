package com.chemist.service;

import com.chemist.model.PetType;
import com.chemist.model.VaccineType;
import com.chemist.repository.PetTypeRepository;
import com.chemist.repository.VaccineTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service for managing configuration data (Pet Types and Vaccine Types)
 */
@Service
@Transactional
public class ConfigurationService {

    private final PetTypeRepository petTypeRepository;
    private final VaccineTypeRepository vaccineTypeRepository;

    @Autowired
    public ConfigurationService(PetTypeRepository petTypeRepository, 
                               VaccineTypeRepository vaccineTypeRepository) {
        this.petTypeRepository = petTypeRepository;
        this.vaccineTypeRepository = vaccineTypeRepository;
    }

    // ========== Pet Type Methods ==========

    /**
     * Get all pet types
     */
    public List<PetType> getAllPetTypes() {
        return petTypeRepository.findAllByOrderByDisplayOrderAsc();
    }

    /**
     * Get all active pet types
     */
    public List<PetType> getActivePetTypes() {
        return petTypeRepository.findByActiveTrueOrderByDisplayOrderAsc();
    }

    /**
     * Get pet type by ID
     */
    public Optional<PetType> getPetTypeById(Long id) {
        return petTypeRepository.findById(id);
    }

    /**
     * Save pet type
     */
    public PetType savePetType(PetType petType) {
        return petTypeRepository.save(petType);
    }

    /**
     * Delete pet type
     */
    public void deletePetType(Long id) {
        petTypeRepository.deleteById(id);
    }

    /**
     * Toggle pet type active status
     */
    public void togglePetTypeStatus(Long id) {
        petTypeRepository.findById(id).ifPresent(petType -> {
            petType.setActive(!petType.getActive());
            petTypeRepository.save(petType);
        });
    }

    /**
     * Check if pet type name exists
     */
    public boolean petTypeNameExists(String name) {
        return petTypeRepository.existsByNameIgnoreCase(name);
    }

    /**
     * Check if pet type name exists (excluding current ID)
     */
    public boolean petTypeNameExists(String name, Long excludeId) {
        Optional<PetType> existing = petTypeRepository.findByNameIgnoreCase(name);
        return existing.isPresent() && !existing.get().getId().equals(excludeId);
    }

    /**
     * Count active pet types
     */
    public long countActivePetTypes() {
        return petTypeRepository.countByActiveTrue();
    }

    // ========== Vaccine Type Methods ==========

    /**
     * Get all vaccine types
     */
    public List<VaccineType> getAllVaccineTypes() {
        return vaccineTypeRepository.findAllByOrderByDisplayOrderAsc();
    }

    /**
     * Get all active vaccine types
     */
    public List<VaccineType> getActiveVaccineTypes() {
        return vaccineTypeRepository.findByActiveTrueOrderByDisplayOrderAsc();
    }

    /**
     * Get vaccine type by ID
     */
    public Optional<VaccineType> getVaccineTypeById(Long id) {
        return vaccineTypeRepository.findById(id);
    }

    /**
     * Save vaccine type
     */
    public VaccineType saveVaccineType(VaccineType vaccineType) {
        return vaccineTypeRepository.save(vaccineType);
    }

    /**
     * Delete vaccine type
     */
    public void deleteVaccineType(Long id) {
        vaccineTypeRepository.deleteById(id);
    }

    /**
     * Toggle vaccine type active status
     */
    public void toggleVaccineTypeStatus(Long id) {
        vaccineTypeRepository.findById(id).ifPresent(vaccineType -> {
            vaccineType.setActive(!vaccineType.getActive());
            vaccineTypeRepository.save(vaccineType);
        });
    }

    /**
     * Check if vaccine type name exists
     */
    public boolean vaccineTypeNameExists(String name) {
        return vaccineTypeRepository.existsByNameIgnoreCase(name);
    }

    /**
     * Check if vaccine type name exists (excluding current ID)
     */
    public boolean vaccineTypeNameExists(String name, Long excludeId) {
        Optional<VaccineType> existing = vaccineTypeRepository.findByNameIgnoreCase(name);
        return existing.isPresent() && !existing.get().getId().equals(excludeId);
    }

    /**
     * Count active vaccine types
     */
    public long countActiveVaccineTypes() {
        return vaccineTypeRepository.countByActiveTrue();
    }
}