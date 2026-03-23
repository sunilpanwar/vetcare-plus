package com.chemist.util;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Utility class for validation operations.
 * Provides common validation methods for medicine data.
 */
public class ValidationUtil {

    private ValidationUtil() {
        // Private constructor to prevent instantiation
    }

    /**
     * Validate barcode format
     * @param barcode the barcode to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidBarcode(String barcode) {
        if (barcode == null || barcode.trim().isEmpty()) {
            return false;
        }
        // Barcode should be alphanumeric and between 1-100 characters
        return barcode.matches("^[a-zA-Z0-9]{1,100}$");
    }

    /**
     * Validate that a string is not empty
     * @param value the string to validate
     * @return true if not empty, false otherwise
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Validate string length
     * @param value the string to validate
     * @param maxLength maximum allowed length
     * @return true if within length, false otherwise
     */
    public static boolean isValidLength(String value, int maxLength) {
        if (value == null) {
            return true; // null is valid for optional fields
        }
        return value.length() <= maxLength;
    }

    /**
     * Validate that a BigDecimal is positive
     * @param value the value to validate
     * @return true if positive, false otherwise
     */
    public static boolean isPositive(BigDecimal value) {
        return value != null && value.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * Validate that an integer is non-negative
     * @param value the value to validate
     * @return true if non-negative, false otherwise
     */
    public static boolean isNonNegative(Integer value) {
        return value != null && value >= 0;
    }

    /**
     * Validate that expiry date is after manufacturing date
     * @param manufacturingDate the manufacturing date
     * @param expiryDate the expiry date
     * @return true if valid, false otherwise
     */
    public static boolean isExpiryAfterManufacturing(LocalDate manufacturingDate, LocalDate expiryDate) {
        if (expiryDate == null) {
            return false;
        }
        if (manufacturingDate == null) {
            return true; // If no manufacturing date, only check expiry exists
        }
        return expiryDate.isAfter(manufacturingDate);
    }

    /**
     * Validate that expiry date is in the future
     * @param expiryDate the expiry date
     * @return true if in future, false otherwise
     */
    public static boolean isExpiryInFuture(LocalDate expiryDate) {
        if (expiryDate == null) {
            return false;
        }
        return expiryDate.isAfter(LocalDate.now());
    }

    /**
     * Validate GST percentage (0-100)
     * @param gstPercentage the GST percentage
     * @return true if valid, false otherwise
     */
    public static boolean isValidGstPercentage(BigDecimal gstPercentage) {
        if (gstPercentage == null) {
            return true; // GST is optional
        }
        return gstPercentage.compareTo(BigDecimal.ZERO) >= 0 &&
               gstPercentage.compareTo(new BigDecimal("100")) <= 0;
    }

    /**
     * Validate that selling price is greater than buying price
     * @param buyingPrice the buying price
     * @param sellingPrice the selling price
     * @return true if selling > buying, false otherwise
     */
    public static boolean isSellingPriceValid(BigDecimal buyingPrice, BigDecimal sellingPrice) {
        if (buyingPrice == null || sellingPrice == null) {
            return false;
        }
        return sellingPrice.compareTo(buyingPrice) >= 0;
    }

    /**
     * Validate that selling price is not greater than MRP
     * @param sellingPrice the selling price
     * @param mrp the maximum retail price
     * @return true if selling <= MRP, false otherwise
     */
    public static boolean isSellingPriceWithinMrp(BigDecimal sellingPrice, BigDecimal mrp) {
        if (sellingPrice == null || mrp == null) {
            return false;
        }
        return sellingPrice.compareTo(mrp) <= 0;
    }

    /**
     * Check if medicine is expired
     * @param expiryDate the expiry date
     * @return true if expired, false otherwise
     */
    public static boolean isExpired(LocalDate expiryDate) {
        if (expiryDate == null) {
            return false;
        }
        return expiryDate.isBefore(LocalDate.now());
    }

    /**
     * Check if medicine is expiring soon (within specified days)
     * @param expiryDate the expiry date
     * @param days number of days to check
     * @return true if expiring soon, false otherwise
     */
    public static boolean isExpiringSoon(LocalDate expiryDate, int days) {
        if (expiryDate == null) {
            return false;
        }
        LocalDate threshold = LocalDate.now().plusDays(days);
        return expiryDate.isBefore(threshold) && !expiryDate.isBefore(LocalDate.now());
    }

    /**
     * Check if stock is low
     * @param quantity current quantity
     * @param threshold low stock threshold
     * @return true if low stock, false otherwise
     */
    public static boolean isLowStock(Integer quantity, Integer threshold) {
        if (quantity == null || threshold == null) {
            return false;
        }
        return quantity > 0 && quantity < threshold;
    }

    /**
     * Check if out of stock
     * @param quantity current quantity
     * @return true if out of stock, false otherwise
     */
    public static boolean isOutOfStock(Integer quantity) {
        return quantity == null || quantity == 0;
    }
}