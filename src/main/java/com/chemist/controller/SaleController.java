package com.chemist.controller;

import com.chemist.model.Sale;
import com.chemist.service.MedicineService;
import com.chemist.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controller for Sales/Billing operations
 */
@Controller
@RequestMapping("/sales")
@RequiredArgsConstructor
public class SaleController {
    
    private final SaleService saleService;
    private final MedicineService medicineService;
    
    /**
     * List all sales
     */
    @GetMapping
    public String listSales(Model model) {
        model.addAttribute("sales", saleService.findAll());
        model.addAttribute("todaysTotal", saleService.getTodaysTotalSales());
        model.addAttribute("todaysCount", saleService.getTodaysSalesCount());
        return "sales/list";
    }
    
    /**
     * Show new bill form
     */
    @GetMapping("/new")
    public String showNewBillForm(Model model) {
        model.addAttribute("sale", new Sale());
        model.addAttribute("medicines", medicineService.findAll());
        return "sales/create";
    }
    
    /**
     * Create new sale
     */
    @PostMapping
    public String createSale(@ModelAttribute Sale sale, RedirectAttributes redirectAttributes) {
        try {
            Sale savedSale = saleService.createSale(sale);
            redirectAttributes.addFlashAttribute("successMessage", "Sale created successfully!");
            return "redirect:/sales/view/" + savedSale.getId();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/sales/new";
        }
    }
    
    /**
     * View sale details
     */
    @GetMapping("/view/{id}")
    public String viewSale(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return saleService.findById(id)
                .map(sale -> {
                    model.addAttribute("sale", sale);
                    return "sales/view";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Sale not found!");
                    return "redirect:/sales";
                });
    }
    
    /**
     * Show today's sales
     */
    @GetMapping("/today")
    public String todaysSales(Model model) {
        model.addAttribute("sales", saleService.findTodaysSales());
        model.addAttribute("todaysTotal", saleService.getTodaysTotalSales());
        model.addAttribute("todaysCount", saleService.getTodaysSalesCount());
        model.addAttribute("filterType", "Today's");
        return "sales/list";
    }
    
    /**
     * Delete sale
     */
    @PostMapping("/delete/{id}")
    public String deleteSale(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            saleService.deleteSale(id);
            redirectAttributes.addFlashAttribute("successMessage", "Sale deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/sales";
    }
}