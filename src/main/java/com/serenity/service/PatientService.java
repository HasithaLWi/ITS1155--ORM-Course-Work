package com.serenity.service;

import com.serenity.entity.Patient;
import java.util.List;
import java.util.Optional;

public interface PatientService {
    Patient save(Patient patient);
    Patient update(Patient patient);
    void delete(Long id);
    Optional<Patient> findById(Long id);
    Optional<Patient> findByCode(String code);
    List<Patient> findAll();
    List<Patient> searchByName(String name);
    List<Patient> findPatientsEnrolledInAllPrograms();
    List<Patient> findPatientsWithPrograms();
}
