package com.chemist.repository;

import com.chemist.model.VaccineType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for VaccineType entity
 */
@Repository
public interface VaccineTypeRepository extends JpaRepository<VaccineType, Long> {

    /**
     * Find all active vaccine types ordered by display order
     */
    List<VaccineType> findByActiveTrueOrderByDisplayOrderAsc();

    /**
     * Find all vaccine types ordered by display order
     */
    List<VaccineType> findAllByOrderByDisplayOrderAsc();

    /**
     * Find vaccine type by name (case-insensitive)
     */
    Optional<VaccineType> findByNameIgnoreCase(String name);

    /**
     * Check if vaccine type name exists (case-insensitive)
     */
    boolean existsByNameIgnoreCase(String name);

    /**
     * Count active vaccine types
     */
    long countByActiveTrue();
}