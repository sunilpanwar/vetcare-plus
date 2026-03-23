package com.chemist.controller;

import com.chemist.model.User;
import com.chemist.service.UserService;
import com.chemist.service.ConfigurationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller for admin user management
 */
@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserService userService;
    private final ConfigurationService configurationService;

    @Autowired
    public AdminController(UserService userService, ConfigurationService configurationService) {
        this.userService = userService;
        this.configurationService = configurationService;
    }

    /**
     * Display admin dashboard
     */
    @GetMapping
    public String adminDashboard(Model model) {
        model.addAttribute("totalUsers", userService.countUsers());
        model.addAttribute("activeUsers", userService.countActiveUsers());
        model.addAttribute("totalPetTypes", configurationService.getAllPetTypes().size());
        model.addAttribute("totalVaccineTypes", configurationService.getAllVaccineTypes().size());
        return "admin/dashboard";
    }

    /**
     * Display list of all users
     */
    @GetMapping("/users")
    public String listUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        model.addAttribute("totalUsers", userService.countUsers());
        model.addAttribute("activeUsers", userService.countActiveUsers());
        return "admin/users/list";
    }

    /**
     * Display form for creating new user
     */
    @GetMapping("/users/new")
    public String showCreateUserForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("isEdit", false);
        return "admin/users/form";
    }

    /**
     * Handle creation of new user
     */
    @PostMapping("/users")
    public String createUser(@ModelAttribute User user,
                            RedirectAttributes redirectAttributes) {
        try {
            // Check if username already exists
            if (userService.usernameExists(user.getUsername())) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "Username already exists. Please choose a different username.");
                return "redirect:/admin/users/new";
            }

            // Check if email already exists
            if (user.getEmail() != null && !user.getEmail().isEmpty() 
                && userService.emailExists(user.getEmail())) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "Email already exists. Please use a different email.");
                return "redirect:/admin/users/new";
            }

            userService.createUser(user);
            redirectAttributes.addFlashAttribute("successMessage", 
                "User created successfully: " + user.getUsername());
            return "redirect:/admin/users";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Error creating user: " + e.getMessage());
            return "redirect:/admin/users/new";
        }
    }

    /**
     * Display form for editing existing user
     */
    @GetMapping("/users/edit/{id}")
    public String showEditUserForm(@PathVariable Long id, Model model, 
                                  RedirectAttributes redirectAttributes) {
        return userService.getUserById(id)
            .map(user -> {
                model.addAttribute("user", user);
                model.addAttribute("isEdit", true);
                return "admin/users/form";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("errorMessage", "User not found");
                return "redirect:/admin/users";
            });
    }

    /**
     * Handle update of existing user
     */
    @PostMapping("/users/{id}")
    public String updateUser(@PathVariable Long id,
                            @ModelAttribute User user,
                            RedirectAttributes redirectAttributes) {
        try {
            userService.updateUser(id, user);
            redirectAttributes.addFlashAttribute("successMessage", 
                "User updated successfully");
            return "redirect:/admin/users";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Error updating user: " + e.getMessage());
            return "redirect:/admin/users/edit/" + id;
        }
    }

    /**
     * Display user details
     */
    @GetMapping("/users/view/{id}")
    public String viewUser(@PathVariable Long id, Model model, 
                          RedirectAttributes redirectAttributes) {
        return userService.getUserById(id)
            .map(user -> {
                model.addAttribute("user", user);
                return "admin/users/view";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("errorMessage", "User not found");
                return "redirect:/admin/users";
            });
    }

    /**
     * Delete user
     */
    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            User user = userService.getUserById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Prevent deleting the last admin
            if ("ADMIN".equals(user.getRole()) && userService.getUsersByRole("ADMIN").size() <= 1) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "Cannot delete the last admin user");
                return "redirect:/admin/users";
            }

            userService.deleteUser(id);
            redirectAttributes.addFlashAttribute("successMessage", 
                "User deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Error deleting user: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

    /**
     * Toggle user enabled/disabled status
     */
    @PostMapping("/users/toggle-status/{id}")
    public String toggleUserStatus(@PathVariable Long id, 
                                   RedirectAttributes redirectAttributes) {
        try {
            User user = userService.getUserById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Prevent disabling the last admin
            if ("ADMIN".equals(user.getRole()) && user.getEnabled() 
                && userService.getUsersByRole("ADMIN").stream()
                    .filter(User::getEnabled).count() <= 1) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "Cannot disable the last active admin user");
                return "redirect:/admin/users";
            }

            userService.toggleUserStatus(id);
            redirectAttributes.addFlashAttribute("successMessage", 
                "User status updated successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Error updating user status: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

    /**
     * Display password reset form
     */
    @GetMapping("/users/reset-password/{id}")
    public String showResetPasswordForm(@PathVariable Long id, Model model, 
                                       RedirectAttributes redirectAttributes) {
        return userService.getUserById(id)
            .map(user -> {
                model.addAttribute("user", user);
                return "admin/users/reset-password";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("errorMessage", "User not found");
                return "redirect:/admin/users";
            });
    }

    /**
     * Handle password reset
     */
    @PostMapping("/users/reset-password/{id}")
    public String resetPassword(@PathVariable Long id,
                               @RequestParam String newPassword,
                               @RequestParam String confirmPassword,
                               RedirectAttributes redirectAttributes) {
        try {
            if (!newPassword.equals(confirmPassword)) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "Passwords do not match");
                return "redirect:/admin/users/reset-password/" + id;
            }

            if (newPassword.length() < 6) {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "Password must be at least 6 characters long");
                return "redirect:/admin/users/reset-password/" + id;
            }

            userService.resetPassword(id, newPassword);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Password reset successfully");
            return "redirect:/admin/users";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Error resetting password: " + e.getMessage());
            return "redirect:/admin/users/reset-password/" + id;
        }
    }
}