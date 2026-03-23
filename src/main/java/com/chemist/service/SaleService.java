package com.chemist.service;

import com.chemist.model.Medicine;
import com.chemist.model.Sale;
import com.chemist.model.SaleItem;
import com.chemist.model.User;
import com.chemist.repository.MedicineRepository;
import com.chemist.repository.SaleRepository;
import com.chemist.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

/**
 * Service for managing sales/billing operations
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class SaleService {

    private final SaleRepository saleRepository;
    private final MedicineRepository medicineRepository;
    private final UserRepository userRepository;

    /**
     * Create a new sale
     */
    @Transactional
    public Sale createSale(Sale sale) {
        // Generate bill number
        sale.setBillNumber(generateBillNumber());
        
        // Set current user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            userRepository.findByUsername(auth.getName()).ifPresent(sale::setUser);
        }
        
        // Calculate totals
        sale.calculateTotals();
        
        // Update medicine stock
        for (SaleItem item : sale.getItems()) {
            Medicine medicine = item.getMedicine();
            int newQuantity = medicine.getQuantity() - item.getQuantity();
            if (newQuantity < 0) {
                throw new IllegalArgumentException("Insufficient stock for: " + medicine.getName());
            }
            medicine.setQuantity(newQuantity);
            medicineRepository.save(medicine);
        }
        
        log.info("Creating sale with bill number: {}", sale.getBillNumber());
        return saleRepository.save(sale);
    }

    /**
     * Generate unique bill number
     */
    private String generateBillNumber() {
        String prefix = "BILL";
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String billNumber = prefix + timestamp;
        
        // Ensure uniqueness
        int counter = 1;
        while (saleRepository.existsByBillNumber(billNumber)) {
            billNumber = prefix + timestamp + "-" + counter++;
        }
        
        return billNumber;
    }

    /**
     * Find sale by ID
     */
    public Optional<Sale> findById(Long id) {
        return saleRepository.findById(id);
    }

    /**
     * Find sale by bill number
     */
    public Optional<Sale> findByBillNumber(String billNumber) {
        return saleRepository.findByBillNumber(billNumber);
    }

    /**
     * Find all sales
     */
    public List<Sale> findAll() {
        return saleRepository.findAll();
    }

    /**
     * Find today's sales
     */
    public List<Sale> findTodaysSales() {
        return saleRepository.findTodaysSales();
    }

    /**
     * Get today's total sales
     */
    public BigDecimal getTodaysTotalSales() {
        return saleRepository.getTodaysTotalSales();
    }

    /**
     * Get today's sales count
     */
    public Long getTodaysSalesCount() {
        return saleRepository.getTodaysSalesCount();
    }

    /**
     * Find sales by customer phone
     */
    public List<Sale> findByCustomerPhone(String phone) {
        return saleRepository.findByCustomerPhoneContaining(phone);
    }

    /**
     * Find sales by customer name
     */
    public List<Sale> findByCustomerName(String name) {
        return saleRepository.findByCustomerNameContainingIgnoreCase(name);
    }

    /**
     * Find sales by date range
     */
    public List<Sale> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return saleRepository.findSalesByDateRange(startDate, endDate);
    }

    /**
     * Get total sales by date range
     */
    public BigDecimal getTotalSalesByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return saleRepository.getTotalSalesByDateRange(startDate, endDate);
    }

    /**
     * Find latest sales
     */
    public List<Sale> findLatestSales() {
        return saleRepository.findTop10ByOrderByCreatedAtDesc();
    }

    /**
     * Delete sale (admin only)
     */
    @Transactional
    public void deleteSale(Long id) {
        Sale sale = saleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Sale not found"));
        
        // Restore medicine stock
        for (SaleItem item : sale.getItems()) {
            Medicine medicine = item.getMedicine();
            medicine.setQuantity(medicine.getQuantity() + item.getQuantity());
            medicineRepository.save(medicine);
        }
        
        saleRepository.delete(sale);
        log.info("Deleted sale: {}", sale.getBillNumber());
    }
}