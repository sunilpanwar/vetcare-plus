package com.chemist.dto;

import com.chemist.model.Medicine;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Data Transfer Object for Medicine entity.
 * Used for transferring medicine data between layers.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicineDTO {

    private Long id;

    @NotBlank(message = "Barcode is required")
    @Size(max = 100, message = "Barcode must not exceed 100 characters")
    private String barcode;

    @NotBlank(message = "Medicine name is required")
    @Size(max = 255, message = "Name must not exceed 255 characters")
    private String name;

    @Size(max = 255, message = "Manufacturer name must not exceed 255 characters")
    private String manufacturer;

    private LocalDate manufacturingDate;

    @NotNull(message = "Expiry date is required")
    private LocalDate expiryDate;

    @NotNull(message = "MRP is required")
    @DecimalMin(value = "0.01", message = "MRP must be greater than 0")
    private BigDecimal mrp;

    @NotNull(message = "Buying price is required")
    @DecimalMin(value = "0.01", message = "Buying price must be greater than 0")
    private BigDecimal buyingPrice;

    @NotNull(message = "Selling price is required")
    @DecimalMin(value = "0.01", message = "Selling price must be greater than 0")
    private BigDecimal sellingPrice;

    @DecimalMin(value = "0.00", message = "GST percentage must be between 0 and 100")
    @DecimalMax(value = "100.00", message = "GST percentage must be between 0 and 100")
    private BigDecimal gstPercentage;

    @NotNull(message = "Quantity is required")
    @Min(value = 0, message = "Quantity cannot be negative")
    private Integer quantity;

    private String description;

    @Size(max = 100, message = "Category must not exceed 100 characters")
    private String category;

    private Boolean isActive;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    /**
     * Convert DTO to Entity
     * @return Medicine entity
     */
    public Medicine toEntity() {
        Medicine medicine = new Medicine();
        medicine.setId(this.id);
        medicine.setBarcode(this.barcode);
        medicine.setName(this.name);
        medicine.setManufacturer(this.manufacturer);
        medicine.setManufacturingDate(this.manufacturingDate);
        medicine.setExpiryDate(this.expiryDate);
        medicine.setMrp(this.mrp);
        medicine.setBuyingPrice(this.buyingPrice);
        medicine.setSellingPrice(this.sellingPrice);
        medicine.setGstPercentage(this.gstPercentage);
        medicine.setQuantity(this.quantity);
        medicine.setDescription(this.description);
        medicine.setCategory(this.category);
        medicine.setIsActive(this.isActive != null ? this.isActive : true);
        return medicine;
    }

    /**
     * Convert Entity to DTO
     * @param medicine the medicine entity
     * @return MedicineDTO
     */
    public static MedicineDTO fromEntity(Medicine medicine) {
        if (medicine == null) {
            return null;
        }

        MedicineDTO dto = new MedicineDTO();
        dto.setId(medicine.getId());
        dto.setBarcode(medicine.getBarcode());
        dto.setName(medicine.getName());
        dto.setManufacturer(medicine.getManufacturer());
        dto.setManufacturingDate(medicine.getManufacturingDate());
        dto.setExpiryDate(medicine.getExpiryDate());
        dto.setMrp(medicine.getMrp());
        dto.setBuyingPrice(medicine.getBuyingPrice());
        dto.setSellingPrice(medicine.getSellingPrice());
        dto.setGstPercentage(medicine.getGstPercentage());
        dto.setQuantity(medicine.getQuantity());
        dto.setDescription(medicine.getDescription());
        dto.setCategory(medicine.getCategory());
        dto.setIsActive(medicine.getIsActive());
        dto.setCreatedAt(medicine.getCreatedAt());
        dto.setUpdatedAt(medicine.getUpdatedAt());
        return dto;
    }

    /**
     * Update entity from DTO (for updates)
     * @param medicine the medicine entity to update
     */
    public void updateEntity(Medicine medicine) {
        if (this.barcode != null) medicine.setBarcode(this.barcode);
        if (this.name != null) medicine.setName(this.name);
        medicine.setManufacturer(this.manufacturer);
        medicine.setManufacturingDate(this.manufacturingDate);
        if (this.expiryDate != null) medicine.setExpiryDate(this.expiryDate);
        if (this.mrp != null) medicine.setMrp(this.mrp);
        if (this.buyingPrice != null) medicine.setBuyingPrice(this.buyingPrice);
        if (this.sellingPrice != null) medicine.setSellingPrice(this.sellingPrice);
        medicine.setGstPercentage(this.gstPercentage);
        if (this.quantity != null) medicine.setQuantity(this.quantity);
        medicine.setDescription(this.description);
        medicine.setCategory(this.category);
        if (this.isActive != null) medicine.setIsActive(this.isActive);
    }
}