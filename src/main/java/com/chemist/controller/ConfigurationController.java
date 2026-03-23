package com.chemist.controller;

import com.chemist.model.PetType;
import com.chemist.model.VaccineType;
import com.chemist.service.ConfigurationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controller for managing configuration (Pet Types and Vaccine Types)
 */
@Controller
@RequestMapping("/admin/config")
@PreAuthorize("hasRole('ADMIN')")
public class ConfigurationController {

    private final ConfigurationService configurationService;

    @Autowired
    public ConfigurationController(ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    // ========== Pet Types ==========

    @GetMapping("/pet-types")
    public String listPetTypes(Model model) {
        model.addAttribute("petTypes", configurationService.getAllPetTypes());
        model.addAttribute("activeCount", configurationService.countActivePetTypes());
        return "admin/config/pet-types";
    }

    @GetMapping("/pet-types/new")
    public String showCreatePetTypeForm(Model model) {
        model.addAttribute("petType", new PetType());
        model.addAttribute("isEdit", false);
        return "admin/config/pet-type-form";
    }

    @PostMapping("/pet-types")
    public String createPetType(@ModelAttribute PetType petType, 
                               RedirectAttributes redirectAttributes) {
        if (configurationService.petTypeNameExists(petType.getName())) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Pet type '" + petType.getName() + "' already exists");
            return "redirect:/admin/config/pet-types/new";
        }

        configurationService.savePetType(petType);
        redirectAttributes.addFlashAttribute("successMessage", 
            "Pet type created successfully");
        return "redirect:/admin/config/pet-types";
    }

    @GetMapping("/pet-types/edit/{id}")
    public String showEditPetTypeForm(@PathVariable Long id, Model model, 
                                     RedirectAttributes redirectAttributes) {
        return configurationService.getPetTypeById(id)
            .map(petType -> {
                model.addAttribute("petType", petType);
                model.addAttribute("isEdit", true);
                return "admin/config/pet-type-form";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("errorMessage", "Pet type not found");
                return "redirect:/admin/config/pet-types";
            });
    }

    @PostMapping("/pet-types/{id}")
    public String updatePetType(@PathVariable Long id, @ModelAttribute PetType petType,
                               RedirectAttributes redirectAttributes) {
        if (configurationService.petTypeNameExists(petType.getName(), id)) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Pet type '" + petType.getName() + "' already exists");
            return "redirect:/admin/config/pet-types/edit/" + id;
        }

        petType.setId(id);
        configurationService.savePetType(petType);
        redirectAttributes.addFlashAttribute("successMessage", 
            "Pet type updated successfully");
        return "redirect:/admin/config/pet-types";
    }

    @PostMapping("/pet-types/delete/{id}")
    public String deletePetType(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            configurationService.deletePetType(id);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Pet type deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Cannot delete pet type. It may be in use.");
        }
        return "redirect:/admin/config/pet-types";
    }

    @PostMapping("/pet-types/toggle/{id}")
    public String togglePetTypeStatus(@PathVariable Long id, 
                                     RedirectAttributes redirectAttributes) {
        configurationService.togglePetTypeStatus(id);
        redirectAttributes.addFlashAttribute("successMessage", 
            "Pet type status updated");
        return "redirect:/admin/config/pet-types";
    }

    // ========== Vaccine Types ==========

    @GetMapping("/vaccine-types")
    public String listVaccineTypes(Model model) {
        model.addAttribute("vaccineTypes", configurationService.getAllVaccineTypes());
        model.addAttribute("activeCount", configurationService.countActiveVaccineTypes());
        return "admin/config/vaccine-types";
    }

    @GetMapping("/vaccine-types/new")
    public String showCreateVaccineTypeForm(Model model) {
        model.addAttribute("vaccineType", new VaccineType());
        model.addAttribute("isEdit", false);
        return "admin/config/vaccine-type-form";
    }

    @PostMapping("/vaccine-types")
    public String createVaccineType(@ModelAttribute VaccineType vaccineType, 
                                   RedirectAttributes redirectAttributes) {
        if (configurationService.vaccineTypeNameExists(vaccineType.getName())) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Vaccine type '" + vaccineType.getName() + "' already exists");
            return "redirect:/admin/config/vaccine-types/new";
        }

        configurationService.saveVaccineType(vaccineType);
        redirectAttributes.addFlashAttribute("successMessage", 
            "Vaccine type created successfully");
        return "redirect:/admin/config/vaccine-types";
    }

    @GetMapping("/vaccine-types/edit/{id}")
    public String showEditVaccineTypeForm(@PathVariable Long id, Model model, 
                                         RedirectAttributes redirectAttributes) {
        return configurationService.getVaccineTypeById(id)
            .map(vaccineType -> {
                model.addAttribute("vaccineType", vaccineType);
                model.addAttribute("isEdit", true);
                return "admin/config/vaccine-type-form";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("errorMessage", "Vaccine type not found");
                return "redirect:/admin/config/vaccine-types";
            });
    }

    @PostMapping("/vaccine-types/{id}")
    public String updateVaccineType(@PathVariable Long id, @ModelAttribute VaccineType vaccineType,
                                   RedirectAttributes redirectAttributes) {
        if (configurationService.vaccineTypeNameExists(vaccineType.getName(), id)) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Vaccine type '" + vaccineType.getName() + "' already exists");
            return "redirect:/admin/config/vaccine-types/edit/" + id;
        }

        vaccineType.setId(id);
        configurationService.saveVaccineType(vaccineType);
        redirectAttributes.addFlashAttribute("successMessage", 
            "Vaccine type updated successfully");
        return "redirect:/admin/config/vaccine-types";
    }

    @PostMapping("/vaccine-types/delete/{id}")
    public String deleteVaccineType(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            configurationService.deleteVaccineType(id);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Vaccine type deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Cannot delete vaccine type. It may be in use.");
        }
        return "redirect:/admin/config/vaccine-types";
    }

    @PostMapping("/vaccine-types/toggle/{id}")
    public String toggleVaccineTypeStatus(@PathVariable Long id, 
                                         RedirectAttributes redirectAttributes) {
        configurationService.toggleVaccineTypeStatus(id);
        redirectAttributes.addFlashAttribute("successMessage", 
            "Vaccine type status updated");
        return "redirect:/admin/config/vaccine-types";
    }
}