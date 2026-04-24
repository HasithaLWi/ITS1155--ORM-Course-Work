package com.serenity.service;

import com.serenity.dao.PatientDao;
import com.serenity.entity.Patient;
import com.serenity.exception.RegistrationException;
import com.serenity.util.ValidationUtil;

import java.util.List;

public class PatientService {

    private final PatientDao patientDao;

    public PatientService() {
        this.patientDao = new PatientDao();
    }

    public void registerPatient(Patient patient) {
        // Validation for User Inputs (Regex-based validation)
        ValidationUtil.validateRequired(patient.getName(), "Patient Name");
        ValidationUtil.validateRequired(patient.getEmail(), "Patient Email");
        ValidationUtil.validateRequired(patient.getPhone(), "Patient Phone");

        ValidationUtil.validateEmail(patient.getEmail());
        ValidationUtil.validatePhone(patient.getPhone());

        // Check for duplicates
        if (patientDao.findByEmail(patient.getEmail()) != null) {
            throw new RegistrationException("Patient with this email already exists.");
        }

        patientDao.save(patient);
    }
    
    public List<Patient> getAllPatients() {
        return patientDao.findAll();
    }
    
    public List<Patient> getPatientsEnrolledInAllPrograms() {
        return patientDao.findPatientsEnrolledInAllPrograms();
    }
    
    public List<Patient> getPatientsWithPrograms() {
        return patientDao.findAllPatientsWithEnrolledPrograms();
    }
}
