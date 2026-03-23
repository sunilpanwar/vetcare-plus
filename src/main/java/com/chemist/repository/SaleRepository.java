package com.chemist.repository;

import com.chemist.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Sale entity
 */
@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    
    /**
     * Find sale by bill number
     */
    Optional<Sale> findByBillNumber(String billNumber);
    
    /**
     * Find sales by customer phone
     */
    List<Sale> findByCustomerPhoneContaining(String phone);
    
    /**
     * Find sales by customer name
     */
    List<Sale> findByCustomerNameContainingIgnoreCase(String name);
    
    /**
     * Find sales by payment method
     */
    List<Sale> findByPaymentMethod(String paymentMethod);
    
    /**
     * Find sales between dates
     */
    List<Sale> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Find today's sales
     */
    @Query("SELECT s FROM Sale s WHERE CAST(s.createdAt AS date) = CURRENT_DATE ORDER BY s.createdAt DESC")
    List<Sale> findTodaysSales();
    
    /**
     * Get total sales for today
     */
    @Query("SELECT COALESCE(SUM(s.total), 0) FROM Sale s WHERE CAST(s.createdAt AS date) = CURRENT_DATE")
    BigDecimal getTodaysTotalSales();
    
    /**
     * Get total sales count for today
     */
    @Query("SELECT COUNT(s) FROM Sale s WHERE CAST(s.createdAt AS date) = CURRENT_DATE")
    Long getTodaysSalesCount();
    
    /**
     * Get sales by date range
     */
    @Query("SELECT s FROM Sale s WHERE s.createdAt >= :startDate AND s.createdAt <= :endDate ORDER BY s.createdAt DESC")
    List<Sale> findSalesByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    /**
     * Get total sales amount by date range
     */
    @Query("SELECT COALESCE(SUM(s.total), 0) FROM Sale s WHERE s.createdAt >= :startDate AND s.createdAt <= :endDate")
    BigDecimal getTotalSalesByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    /**
     * Find latest sales
     */
    List<Sale> findTop10ByOrderByCreatedAtDesc();
    
    /**
     * Check if bill number exists
     */
    boolean existsByBillNumber(String billNumber);
}