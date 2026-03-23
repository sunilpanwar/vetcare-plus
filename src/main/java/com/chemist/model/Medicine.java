package com.chemist.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entity class representing a Medicine in the chemist shop inventory.
 * This class is mapped to the 'medicine' table in the H2 database.
 */
@Entity
@Table(name = "medicine", indexes = {
    @Index(name = "idx_barcode", columnList = "barcode"),
    @Index(name = "idx_name", columnList = "name"),
    @Index(name = "idx_expiry_date", columnList = "expiry_date"),
    @Index(name = "idx_category", columnList = "category"),
    @Index(name = "idx_is_active", columnList = "is_active")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "barcode", unique = true, nullable = false, length = 100)
    @NotBlank(message = "Barcode is required")
    @Size(max = 100, message = "Barcode must not exceed 100 characters")
    private String barcode;

    @Column(name = "name", nullable = false, length = 255)
    @NotBlank(message = "Medicine name is required")
    @Size(max = 255, message = "Name must not exceed 255 characters")
    private String name;

    @Column(name = "manufacturer", length = 255)
    @Size(max = 255, message = "Manufacturer name must not exceed 255 characters")
    private String manufacturer;

    @Column(name = "manufacturing_date")
    private LocalDate manufacturingDate;

    @Column(name = "expiry_date", nullable = false)
    @NotNull(message = "Expiry date is required")
    private LocalDate expiryDate;

    @Column(name = "mrp", nullable = false, precision = 10, scale = 2)
    @NotNull(message = "MRP is required")
    @DecimalMin(value = "0.01", message = "MRP must be greater than 0")
    private BigDecimal mrp;

    @Column(name = "buying_price", nullable = false, precision = 10, scale = 2)
    @NotNull(message = "Buying price is required")
    @DecimalMin(value = "0.01", message = "Buying price must be greater than 0")
    private BigDecimal buyingPrice;

    @Column(name = "selling_price", nullable = false, precision = 10, scale = 2)
    @NotNull(message = "Selling price is required")
    @DecimalMin(value = "0.01", message = "Selling price must be greater than 0")
    private BigDecimal sellingPrice;

    @Column(name = "gst_percentage", precision = 5, scale = 2)
    @DecimalMin(value = "0.00", message = "GST percentage must be between 0 and 100")
    @DecimalMax(value = "100.00", message = "GST percentage must be between 0 and 100")
    private BigDecimal gstPercentage;

    @Column(name = "quantity", nullable = false)
    @NotNull(message = "Quantity is required")
    @Min(value = 0, message = "Quantity cannot be negative")
    private Integer quantity;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "category", length = 100)
    @Size(max = 100, message = "Category must not exceed 100 characters")
    private String category;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Calculate profit per unit (selling price - buying price)
     */
    @Transient
    public BigDecimal getProfitPerUnit() {
        if (sellingPrice != null && buyingPrice != null) {
            return sellingPrice.subtract(buyingPrice);
        }
        return BigDecimal.ZERO;
    }

    /**
     * Calculate total stock value based on buying price
     */
    @Transient
    public BigDecimal getStockValue() {
        if (buyingPrice != null && quantity != null) {
            return buyingPrice.multiply(BigDecimal.valueOf(quantity));
        }
        return BigDecimal.ZERO;
    }

    /**
     * Calculate potential revenue based on selling price
     */
    @Transient
    public BigDecimal getPotentialRevenue() {
        if (sellingPrice != null && quantity != null) {
            return sellingPrice.multiply(BigDecimal.valueOf(quantity));
        }
        return BigDecimal.ZERO;
    }

    /**
     * Get stock status based on quantity
     */
    @Transient
    public String getStockStatus() {
        if (quantity == null || quantity == 0) {
            return "Out of Stock";
        } else if (quantity < 10) {
            return "Low Stock";
        } else {
            return "In Stock";
        }
    }

    /**
     * Get expiry status
     */
    @Transient
    public String getExpiryStatus() {
        if (expiryDate == null) {
            return "Unknown";
        }
        LocalDate today = LocalDate.now();
        if (expiryDate.isBefore(today)) {
            return "Expired";
        } else if (expiryDate.isBefore(today.plusDays(30))) {
            return "Expiring Soon";
        } else {
            return "Valid";
        }
    }

    /**
     * Check if medicine is expired
     */
    @Transient
    public boolean isExpired() {
        return expiryDate != null && expiryDate.isBefore(LocalDate.now());
    }

    /**
     * Check if medicine is low on stock
     */
    @Transient
    public boolean isLowStock() {
        return quantity != null && quantity > 0 && quantity < 10;
    }

    /**
     * Check if medicine is out of stock
     */
    @Transient
    public boolean isOutOfStock() {
        return quantity == null || quantity == 0;
    }
}