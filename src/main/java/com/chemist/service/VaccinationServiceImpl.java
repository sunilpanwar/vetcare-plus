package com.chemist.service;

import com.chemist.model.Vaccination;
import com.chemist.repository.VaccinationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of VaccinationService
 */
@Service
@Transactional
public class VaccinationServiceImpl implements VaccinationService {

    private final VaccinationRepository vaccinationRepository;

    @Autowired
    public VaccinationServiceImpl(VaccinationRepository vaccinationRepository) {
        this.vaccinationRepository = vaccinationRepository;
    }

    @Override
    public List<Vaccination> getAllVaccinations() {
        return vaccinationRepository.findAll();
    }

    @Override
    public Optional<Vaccination> getVaccinationById(Long id) {
        return vaccinationRepository.findById(id);
    }

    @Override
    public Vaccination saveVaccination(Vaccination vaccination) {
        return vaccinationRepository.save(vaccination);
    }

    @Override
    public void deleteVaccination(Long id) {
        vaccinationRepository.deleteById(id);
    }

    @Override
    public List<Vaccination> searchByPetName(String petName) {
        return vaccinationRepository.findByPetNameContainingIgnoreCase(petName);
    }

    @Override
    public List<Vaccination> searchByOwnerName(String ownerName) {
        return vaccinationRepository.findByOwnerNameContainingIgnoreCase(ownerName);
    }

    @Override
    public List<Vaccination> getVaccinationsByPetType(String petType) {
        return vaccinationRepository.findByPetType(petType);
    }

    @Override
    public List<Vaccination> getVaccinationsByVaccineType(String vaccineType) {
        return vaccinationRepository.findByVaccineType(vaccineType);
    }

    @Override
    public List<Vaccination> getOverdueVaccinations() {
        return vaccinationRepository.findOverdueVaccinations();
    }

    @Override
    public List<Vaccination> getVaccinationsDueSoon() {
        LocalDate thirtyDaysFromNow = LocalDate.now().plusDays(30);
        return vaccinationRepository.findVaccinationsDueSoon(thirtyDaysFromNow);
    }

    @Override
    public List<Vaccination> getAllVaccinationsOrderedByDate() {
        return vaccinationRepository.findAllByOrderByVaccinationDateDesc();
    }

    @Override
    public List<Vaccination> getAllVaccinationsOrderedByDueDate() {
        return vaccinationRepository.findAllByOrderByNextDueDateAsc();
    }

    @Override
    public long getOverdueCount() {
        return vaccinationRepository.countOverdueVaccinations();
    }

    @Override
    public long getDueSoonCount() {
        LocalDate thirtyDaysFromNow = LocalDate.now().plusDays(30);
        return vaccinationRepository.countVaccinationsDueSoon(thirtyDaysFromNow);
    }

    @Override
    public long getTotalCount() {
        return vaccinationRepository.count();
    }
}