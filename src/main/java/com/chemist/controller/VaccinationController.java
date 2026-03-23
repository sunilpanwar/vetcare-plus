package com.chemist.controller;

import com.chemist.model.Vaccination;
import com.chemist.service.VaccinationService;
import com.chemist.service.ConfigurationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller for managing pet vaccinations
 */
@Controller
@RequestMapping("/vaccinations")
public class VaccinationController {

    private final VaccinationService vaccinationService;
    private final ConfigurationService configurationService;

    @Autowired
    public VaccinationController(VaccinationService vaccinationService,
                                ConfigurationService configurationService) {
        this.vaccinationService = vaccinationService;
        this.configurationService = configurationService;
    }

    /**
     * Display list of all vaccinations
     */
    @GetMapping
    public String listVaccinations(Model model) {
        List<Vaccination> vaccinations = vaccinationService.getAllVaccinationsOrderedByDate();
        model.addAttribute("vaccinations", vaccinations);
        model.addAttribute("totalCount", vaccinationService.getTotalCount());
        model.addAttribute("overdueCount", vaccinationService.getOverdueCount());
        model.addAttribute("dueSoonCount", vaccinationService.getDueSoonCount());
        model.addAttribute("filterType", null);
        return "vaccinations/list";
    }

    /**
     * Display form for creating new vaccination
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("vaccination", new Vaccination());
        model.addAttribute("isEdit", false);
        model.addAttribute("petTypes", configurationService.getActivePetTypes());
        model.addAttribute("vaccineTypes", configurationService.getActiveVaccineTypes());
        return "vaccinations/form";
    }

    /**
     * Handle creation of new vaccination
     */
    @PostMapping
    public String createVaccination(@Valid @ModelAttribute Vaccination vaccination,
                                   BindingResult result,
                                   RedirectAttributes redirectAttributes,
                                   Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", false);
            model.addAttribute("petTypes", configurationService.getActivePetTypes());
            model.addAttribute("vaccineTypes", configurationService.getActiveVaccineTypes());
            return "vaccinations/form";
        }

        vaccinationService.saveVaccination(vaccination);
        redirectAttributes.addFlashAttribute("successMessage", 
            "Vaccination record created successfully for " + vaccination.getPetName());
        return "redirect:/vaccinations";
    }

    /**
     * Display form for editing existing vaccination
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return vaccinationService.getVaccinationById(id)
            .map(vaccination -> {
                model.addAttribute("vaccination", vaccination);
                model.addAttribute("isEdit", true);
                model.addAttribute("petTypes", configurationService.getActivePetTypes());
                model.addAttribute("vaccineTypes", configurationService.getActiveVaccineTypes());
                return "vaccinations/form";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("errorMessage", "Vaccination record not found");
                return "redirect:/vaccinations";
            });
    }

    /**
     * Handle update of existing vaccination
     */
    @PostMapping("/{id}")
    public String updateVaccination(@PathVariable Long id,
                                   @Valid @ModelAttribute Vaccination vaccination,
                                   BindingResult result,
                                   RedirectAttributes redirectAttributes,
                                   Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", true);
            model.addAttribute("petTypes", configurationService.getActivePetTypes());
            model.addAttribute("vaccineTypes", configurationService.getActiveVaccineTypes());
            return "vaccinations/form";
        }

        vaccination.setId(id);
        vaccinationService.saveVaccination(vaccination);
        redirectAttributes.addFlashAttribute("successMessage", 
            "Vaccination record updated successfully");
        return "redirect:/vaccinations";
    }

    /**
     * Display vaccination details
     */
    @GetMapping("/view/{id}")
    public String viewVaccination(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return vaccinationService.getVaccinationById(id)
            .map(vaccination -> {
                model.addAttribute("vaccination", vaccination);
                return "vaccinations/view";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("errorMessage", "Vaccination record not found");
                return "redirect:/vaccinations";
            });
    }

    /**
     * Delete vaccination
     */
    @PostMapping("/delete/{id}")
    public String deleteVaccination(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            vaccinationService.deleteVaccination(id);
            redirectAttributes.addFlashAttribute("successMessage", "Vaccination record deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting vaccination record");
        }
        return "redirect:/vaccinations";
    }

    /**
     * Search vaccinations by pet name
     */
    @GetMapping("/search")
    public String searchVaccinations(@RequestParam(required = false) String petName,
                                    @RequestParam(required = false) String ownerName,
                                    Model model) {
        List<Vaccination> vaccinations;
        
        if (petName != null && !petName.trim().isEmpty()) {
            vaccinations = vaccinationService.searchByPetName(petName);
            model.addAttribute("searchQuery", petName);
            model.addAttribute("searchType", "pet");
        } else if (ownerName != null && !ownerName.trim().isEmpty()) {
            vaccinations = vaccinationService.searchByOwnerName(ownerName);
            model.addAttribute("searchQuery", ownerName);
            model.addAttribute("searchType", "owner");
        } else {
            vaccinations = vaccinationService.getAllVaccinations();
        }

        model.addAttribute("vaccinations", vaccinations);
        model.addAttribute("totalCount", vaccinationService.getTotalCount());
        model.addAttribute("overdueCount", vaccinationService.getOverdueCount());
        model.addAttribute("dueSoonCount", vaccinationService.getDueSoonCount());
        return "vaccinations/list";
    }

    /**
     * Display overdue vaccinations
     */
    @GetMapping("/overdue")
    public String showOverdueVaccinations(Model model) {
        List<Vaccination> vaccinations = vaccinationService.getOverdueVaccinations();
        model.addAttribute("vaccinations", vaccinations);
        model.addAttribute("totalCount", vaccinationService.getTotalCount());
        model.addAttribute("overdueCount", vaccinationService.getOverdueCount());
        model.addAttribute("dueSoonCount", vaccinationService.getDueSoonCount());
        model.addAttribute("filterType", "Overdue");
        return "vaccinations/list";
    }

    /**
     * Display vaccinations due soon
     */
    @GetMapping("/due-soon")
    public String showDueSoonVaccinations(Model model) {
        List<Vaccination> vaccinations = vaccinationService.getVaccinationsDueSoon();
        model.addAttribute("vaccinations", vaccinations);
        model.addAttribute("totalCount", vaccinationService.getTotalCount());
        model.addAttribute("overdueCount", vaccinationService.getOverdueCount());
        model.addAttribute("dueSoonCount", vaccinationService.getDueSoonCount());
        model.addAttribute("filterType", "Due Soon");
        return "vaccinations/list";
    }

    /**
     * Filter by pet type
     */
    @GetMapping("/pet-type/{type}")
    public String filterByPetType(@PathVariable String type, Model model) {
        List<Vaccination> vaccinations = vaccinationService.getVaccinationsByPetType(type);
        model.addAttribute("vaccinations", vaccinations);
        model.addAttribute("totalCount", vaccinationService.getTotalCount());
        model.addAttribute("overdueCount", vaccinationService.getOverdueCount());
        model.addAttribute("dueSoonCount", vaccinationService.getDueSoonCount());
        model.addAttribute("filterType", type);
        return "vaccinations/list";
    }
}