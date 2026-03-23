package com.chemist.controller;

import com.chemist.dto.MedicineDTO;
import com.chemist.model.Medicine;
import com.chemist.service.ExportService;
import com.chemist.service.MedicineService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Web Controller for Medicine management UI.
 * Handles all web-based CRUD operations for medicines.
 */
@Controller
@RequestMapping("/medicines")
public class MedicineController {

    private final MedicineService medicineService;
    private final ExportService exportService;

    @Autowired
    public MedicineController(MedicineService medicineService, ExportService exportService) {
        this.medicineService = medicineService;
        this.exportService = exportService;
    }

    /**
     * Display list of all medicines
     */
    @GetMapping
    public String listMedicines(Model model) {
        List<Medicine> medicines = medicineService.findAll();
        model.addAttribute("medicines", medicines);
        model.addAttribute("totalCount", medicineService.getTotalMedicineCount());
        model.addAttribute("lowStockCount", medicineService.getLowStockCount(10));
        model.addAttribute("expiredCount", medicineService.getExpiredMedicineCount());
        return "medicines/list";
    }

    /**
     * Show form to add new medicine
     */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("medicineDTO", new MedicineDTO());
        model.addAttribute("isEdit", false);
        return "medicines/form";
    }

    /**
     * Handle form submission to add new medicine
     */
    @PostMapping
    public String addMedicine(@Valid @ModelAttribute("medicineDTO") MedicineDTO medicineDTO,
                            BindingResult result,
                            RedirectAttributes redirectAttributes,
                            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "medicines/form";
        }

        try {
            medicineService.saveMedicine(medicineDTO);
            redirectAttributes.addFlashAttribute("successMessage", "Medicine added successfully!");
            return "redirect:/medicines";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("isEdit", false);
            return "medicines/form";
        }
    }

    /**
     * Show form to edit existing medicine
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return medicineService.findById(id)
                .map(medicine -> {
                    model.addAttribute("medicineDTO", MedicineDTO.fromEntity(medicine));
                    model.addAttribute("isEdit", true);
                    return "medicines/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Medicine not found!");
                    return "redirect:/medicines";
                });
    }

    /**
     * Handle form submission to update medicine
     */
    @PostMapping("/edit/{id}")
    public String updateMedicine(@PathVariable Long id,
                               @Valid @ModelAttribute("medicineDTO") MedicineDTO medicineDTO,
                               BindingResult result,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "medicines/form";
        }

        try {
            medicineService.updateMedicine(id, medicineDTO);
            redirectAttributes.addFlashAttribute("successMessage", "Medicine updated successfully!");
            return "redirect:/medicines";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("isEdit", true);
            return "medicines/form";
        }
    }

    /**
     * View medicine details
     */
    @GetMapping("/view/{id}")
    public String viewMedicine(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return medicineService.findById(id)
                .map(medicine -> {
                    model.addAttribute("medicine", medicine);
                    return "medicines/view";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Medicine not found!");
                    return "redirect:/medicines";
                });
    }

    /**
     * Delete medicine (soft delete)
     */
    @PostMapping("/delete/{id}")
    public String deleteMedicine(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            medicineService.deleteMedicine(id);
            redirectAttributes.addFlashAttribute("successMessage", "Medicine deleted successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/medicines";
    }

    /**
     * Search medicines by name
     */
    @GetMapping("/search")
    public String searchMedicines(@RequestParam(required = false) String name, Model model) {
        List<Medicine> medicines;
        if (name != null && !name.trim().isEmpty()) {
            medicines = medicineService.searchByName(name);
            model.addAttribute("searchQuery", name);
        } else {
            medicines = medicineService.findAll();
        }
        model.addAttribute("medicines", medicines);
        model.addAttribute("totalCount", medicineService.getTotalMedicineCount());
        model.addAttribute("lowStockCount", medicineService.getLowStockCount(10));
        model.addAttribute("expiredCount", medicineService.getExpiredMedicineCount());
        return "medicines/list";
    }

    /**
     * Show expired medicines
     */
    @GetMapping("/expired")
    public String showExpiredMedicines(Model model) {
        List<Medicine> medicines = medicineService.findExpiredMedicines();
        model.addAttribute("medicines", medicines);
        model.addAttribute("filterType", "Expired");
        model.addAttribute("totalCount", medicineService.getTotalMedicineCount());
        model.addAttribute("lowStockCount", medicineService.getLowStockCount(10));
        model.addAttribute("expiredCount", medicineService.getExpiredMedicineCount());
        return "medicines/list";
    }

    /**
     * Show low stock medicines
     */
    @GetMapping("/low-stock")
    public String showLowStockMedicines(Model model) {
        List<Medicine> medicines = medicineService.findLowStockMedicines(10);
        model.addAttribute("medicines", medicines);
        model.addAttribute("filterType", "Low Stock");
        model.addAttribute("totalCount", medicineService.getTotalMedicineCount());
        model.addAttribute("lowStockCount", medicineService.getLowStockCount(10));
        model.addAttribute("expiredCount", medicineService.getExpiredMedicineCount());
        return "medicines/list";
    }

    /**
     * Show out of stock medicines
     */
    @GetMapping("/out-of-stock")
    public String showOutOfStockMedicines(Model model) {
        List<Medicine> medicines = medicineService.findOutOfStockMedicines();
        model.addAttribute("medicines", medicines);
        model.addAttribute("filterType", "Out of Stock");
        model.addAttribute("totalCount", medicineService.getTotalMedicineCount());
        model.addAttribute("lowStockCount", medicineService.getLowStockCount(10));
        model.addAttribute("expiredCount", medicineService.getExpiredMedicineCount());
        return "medicines/list";
    }

    /**
     * Export all medicines to Excel
     */
    @GetMapping("/export/excel")
    public ResponseEntity<byte[]> exportToExcel() {
        try {
            List<Medicine> medicines = medicineService.findAll();
            byte[] excelData = exportService.exportToExcel(medicines);
            
            String filename = "medicines_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".xlsx";
            
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(excelData);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Export all medicines to PDF
     */
    @GetMapping("/export/pdf")
    public ResponseEntity<byte[]> exportToPdf() {
        try {
            List<Medicine> medicines = medicineService.findAll();
            byte[] pdfData = exportService.exportToPdf(medicines);
            
            String filename = "medicines_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".pdf";
            
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfData);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}