package com.serenity.dao;

import com.serenity.entity.Patient;
import java.util.List;
import java.util.Optional;

public interface PatientDAO extends GenericDAO<Patient, Long> {
    Optional<Patient> findByCode(String code);
    Optional<Patient> findByEmail(String email);
    List<Patient> findByNameContaining(String name);
    List<Patient> findPatientsEnrolledInAllPrograms();
    List<Patient> findPatientsWithPrograms();
    boolean existsByCode(String code);
    boolean existsByEmail(String email);
}
