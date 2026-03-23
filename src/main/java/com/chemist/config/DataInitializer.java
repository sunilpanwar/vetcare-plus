package com.chemist.config;

import com.chemist.dto.MedicineDTO;
import com.chemist.model.User;
import com.chemist.model.PetType;
import com.chemist.model.VaccineType;
import com.chemist.repository.UserRepository;
import com.chemist.repository.PetTypeRepository;
import com.chemist.repository.VaccineTypeRepository;
import com.chemist.service.MedicineService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Configuration class to initialize sample data on application startup.
 * This is optional and can be disabled by commenting out the @Bean annotation.
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final MedicineService medicineService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PetTypeRepository petTypeRepository;
    private final VaccineTypeRepository vaccineTypeRepository;

    /**
     * Initialize sample medicine data if database is empty.
     * Comment out @Bean annotation to disable auto-initialization.
     */
    @Bean
    public CommandLineRunner initData() {
        return args -> {
            // Initialize default users if not exists
            if (!userRepository.existsByUsername("admin")) {
                log.info("Creating default admin user...");
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setFullName("System Administrator");
                admin.setEmail("admin@vetcareplus.com");
                admin.setPhone("+91-9876543210");
                admin.setRole("ADMIN");
                admin.setEnabled(true);
                userRepository.save(admin);
                log.info("Default admin user created successfully!");
                log.info("Username: admin, Password: admin123");
            }

            // Create a regular user for testing
            if (!userRepository.existsByUsername("user")) {
                log.info("Creating default regular user...");
                User user = new User();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user123"));
                user.setFullName("Regular User");
                user.setEmail("user@vetcareplus.com");
                user.setPhone("+91-9876543211");
                user.setRole("USER");
                user.setEnabled(true);
                userRepository.save(user);
                log.info("Default regular user created successfully!");
                log.info("Username: user, Password: user123");
            }

            // Create a manager user for testing
            if (!userRepository.existsByUsername("manager")) {
                log.info("Creating default manager user...");
                User manager = new User();
                manager.setUsername("manager");
                manager.setPassword(passwordEncoder.encode("manager123"));
                manager.setFullName("Shop Manager");
                manager.setEmail("manager@vetcareplus.com");
                manager.setPhone("+91-9876543212");
                manager.setRole("MANAGER");
                manager.setEnabled(true);
                userRepository.save(manager);
                log.info("Default manager user created successfully!");
                log.info("Username: manager, Password: manager123");
            }

            // Initialize default pet types if not exists
            if (petTypeRepository.count() == 0) {
                log.info("Creating default pet types...");
                
                PetType dog = new PetType();
                dog.setName("Dog");
                dog.setDescription("Canine pets");
                dog.setActive(true);
                dog.setDisplayOrder(1);
                petTypeRepository.save(dog);
                
                PetType cat = new PetType();
                cat.setName("Cat");
                cat.setDescription("Feline pets");
                cat.setActive(true);
                cat.setDisplayOrder(2);
                petTypeRepository.save(cat);
                
                PetType bird = new PetType();
                bird.setName("Bird");
                bird.setDescription("Avian pets");
                bird.setActive(true);
                bird.setDisplayOrder(3);
                petTypeRepository.save(bird);
                
                PetType rabbit = new PetType();
                rabbit.setName("Rabbit");
                rabbit.setDescription("Lagomorph pets");
                rabbit.setActive(true);
                rabbit.setDisplayOrder(4);
                petTypeRepository.save(rabbit);
                
                PetType hamster = new PetType();
                hamster.setName("Hamster");
                hamster.setDescription("Small rodent pets");
                hamster.setActive(true);
                hamster.setDisplayOrder(5);
                petTypeRepository.save(hamster);
                
                log.info("Default pet types created successfully!");
            }

            // Initialize default vaccine types if not exists
            if (vaccineTypeRepository.count() == 0) {
                log.info("Creating default vaccine types...");
                
                VaccineType rabies = new VaccineType();
                rabies.setName("Rabies");
                rabies.setDescription("Protection against rabies virus");
                rabies.setRecommendedFor("Dogs, Cats");
                rabies.setActive(true);
                rabies.setDisplayOrder(1);
                vaccineTypeRepository.save(rabies);
                
                VaccineType distemper = new VaccineType();
                distemper.setName("Distemper");
                distemper.setDescription("Protection against canine distemper virus");
                distemper.setRecommendedFor("Dogs");
                distemper.setActive(true);
                distemper.setDisplayOrder(2);
                vaccineTypeRepository.save(distemper);
                
                VaccineType parvovirus = new VaccineType();
                parvovirus.setName("Parvovirus");
                parvovirus.setDescription("Protection against canine parvovirus");
                parvovirus.setRecommendedFor("Dogs");
                parvovirus.setActive(true);
                parvovirus.setDisplayOrder(3);
                vaccineTypeRepository.save(parvovirus);
                
                VaccineType hepatitis = new VaccineType();
                hepatitis.setName("Hepatitis");
                hepatitis.setDescription("Protection against infectious canine hepatitis");
                hepatitis.setRecommendedFor("Dogs");
                hepatitis.setActive(true);
                hepatitis.setDisplayOrder(4);
                vaccineTypeRepository.save(hepatitis);
                
                VaccineType leptospirosis = new VaccineType();
                leptospirosis.setName("Leptospirosis");
                leptospirosis.setDescription("Protection against leptospira bacteria");
                leptospirosis.setRecommendedFor("Dogs");
                leptospirosis.setActive(true);
                leptospirosis.setDisplayOrder(5);
                vaccineTypeRepository.save(leptospirosis);
                
                VaccineType bordetella = new VaccineType();
                bordetella.setName("Bordetella");
                bordetella.setDescription("Protection against kennel cough");
                bordetella.setRecommendedFor("Dogs");
                bordetella.setActive(true);
                bordetella.setDisplayOrder(6);
                vaccineTypeRepository.save(bordetella);
                
                VaccineType felineLeukemia = new VaccineType();
                felineLeukemia.setName("Feline Leukemia");
                felineLeukemia.setDescription("Protection against feline leukemia virus");
                felineLeukemia.setRecommendedFor("Cats");
                felineLeukemia.setActive(true);
                felineLeukemia.setDisplayOrder(7);
                vaccineTypeRepository.save(felineLeukemia);
                
                VaccineType fvrcp = new VaccineType();
                fvrcp.setName("FVRCP");
                fvrcp.setDescription("Feline Viral Rhinotracheitis, Calicivirus, Panleukopenia");
                fvrcp.setRecommendedFor("Cats");
                fvrcp.setActive(true);
                fvrcp.setDisplayOrder(8);
                vaccineTypeRepository.save(fvrcp);
                
                log.info("Default vaccine types created successfully!");
            }

            // Check if data already exists
            if (medicineService.getTotalMedicineCount() > 0) {
                log.info("Database already contains medicine data. Skipping initialization.");
                return;
            }

            log.info("Initializing sample medicine data...");

            // Sample Medicine 1: Paracetamol
            MedicineDTO paracetamol = new MedicineDTO();
            paracetamol.setBarcode("8901234567890");
            paracetamol.setName("Paracetamol 500mg");
            paracetamol.setManufacturer("ABC Pharma");
            paracetamol.setManufacturingDate(LocalDate.of(2024, 1, 15));
            paracetamol.setExpiryDate(LocalDate.of(2026, 1, 15));
            paracetamol.setMrp(new BigDecimal("50.00"));
            paracetamol.setBuyingPrice(new BigDecimal("35.00"));
            paracetamol.setSellingPrice(new BigDecimal("45.00"));
            paracetamol.setGstPercentage(new BigDecimal("12.00"));
            paracetamol.setQuantity(100);
            paracetamol.setDescription("Pain reliever and fever reducer");
            paracetamol.setCategory("Tablet");
            medicineService.saveMedicine(paracetamol);

            // Sample Medicine 2: Amoxicillin
            MedicineDTO amoxicillin = new MedicineDTO();
            amoxicillin.setBarcode("8901234567891");
            amoxicillin.setName("Amoxicillin 250mg");
            amoxicillin.setManufacturer("XYZ Pharma");
            amoxicillin.setManufacturingDate(LocalDate.of(2024, 2, 20));
            amoxicillin.setExpiryDate(LocalDate.of(2025, 8, 20));
            amoxicillin.setMrp(new BigDecimal("120.00"));
            amoxicillin.setBuyingPrice(new BigDecimal("85.00"));
            amoxicillin.setSellingPrice(new BigDecimal("110.00"));
            amoxicillin.setGstPercentage(new BigDecimal("12.00"));
            amoxicillin.setQuantity(50);
            amoxicillin.setDescription("Antibiotic for bacterial infections");
            amoxicillin.setCategory("Capsule");
            medicineService.saveMedicine(amoxicillin);

            // Sample Medicine 3: Cough Syrup
            MedicineDTO coughSyrup = new MedicineDTO();
            coughSyrup.setBarcode("8901234567892");
            coughSyrup.setName("Cough Syrup 100ml");
            coughSyrup.setManufacturer("DEF Pharma");
            coughSyrup.setManufacturingDate(LocalDate.of(2024, 3, 10));
            coughSyrup.setExpiryDate(LocalDate.of(2025, 3, 10));
            coughSyrup.setMrp(new BigDecimal("85.00"));
            coughSyrup.setBuyingPrice(new BigDecimal("60.00"));
            coughSyrup.setSellingPrice(new BigDecimal("75.00"));
            coughSyrup.setGstPercentage(new BigDecimal("18.00"));
            coughSyrup.setQuantity(30);
            coughSyrup.setDescription("Relief from cough and cold");
            coughSyrup.setCategory("Syrup");
            medicineService.saveMedicine(coughSyrup);

            // Sample Medicine 4: Vitamin C (Low Stock)
            MedicineDTO vitaminC = new MedicineDTO();
            vitaminC.setBarcode("8901234567893");
            vitaminC.setName("Vitamin C 500mg");
            vitaminC.setManufacturer("Health Plus");
            vitaminC.setManufacturingDate(LocalDate.of(2024, 1, 1));
            vitaminC.setExpiryDate(LocalDate.of(2026, 12, 31));
            vitaminC.setMrp(new BigDecimal("150.00"));
            vitaminC.setBuyingPrice(new BigDecimal("100.00"));
            vitaminC.setSellingPrice(new BigDecimal("135.00"));
            vitaminC.setGstPercentage(new BigDecimal("12.00"));
            vitaminC.setQuantity(5); // Low stock
            vitaminC.setDescription("Vitamin C supplement for immunity");
            vitaminC.setCategory("Tablet");
            medicineService.saveMedicine(vitaminC);

            // Sample Medicine 5: Aspirin (Expiring Soon)
            MedicineDTO aspirin = new MedicineDTO();
            aspirin.setBarcode("8901234567894");
            aspirin.setName("Aspirin 75mg");
            aspirin.setManufacturer("CardioMed");
            aspirin.setManufacturingDate(LocalDate.of(2023, 4, 1));
            aspirin.setExpiryDate(LocalDate.now().plusDays(20)); // Expiring soon
            aspirin.setMrp(new BigDecimal("80.00"));
            aspirin.setBuyingPrice(new BigDecimal("55.00"));
            aspirin.setSellingPrice(new BigDecimal("70.00"));
            aspirin.setGstPercentage(new BigDecimal("12.00"));
            aspirin.setQuantity(25);
            aspirin.setDescription("Blood thinner for heart health");
            aspirin.setCategory("Tablet");
            medicineService.saveMedicine(aspirin);

            log.info("Sample data initialization completed successfully!");
            log.info("Total medicines in database: {}", medicineService.getTotalMedicineCount());
        };
    }
}