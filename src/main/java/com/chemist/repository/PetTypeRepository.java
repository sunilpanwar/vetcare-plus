package com.chemist.repository;

import com.chemist.model.PetType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for PetType entity
 */
@Repository
public interface PetTypeRepository extends JpaRepository<PetType, Long> {

    /**
     * Find all active pet types ordered by display order
     */
    List<PetType> findByActiveTrueOrderByDisplayOrderAsc();

    /**
     * Find all pet types ordered by display order
     */
    List<PetType> findAllByOrderByDisplayOrderAsc();

    /**
     * Find pet type by name (case-insensitive)
     */
    Optional<PetType> findByNameIgnoreCase(String name);

    /**
     * Check if pet type name exists (case-insensitive)
     */
    boolean existsByNameIgnoreCase(String name);

    /**
     * Count active pet types
     */
    long countByActiveTrue();
}