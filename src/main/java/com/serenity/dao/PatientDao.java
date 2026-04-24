package com.serenity.dao;

import com.serenity.entity.Patient;
import com.serenity.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class PatientDao extends GenericDao<Patient> {

    public PatientDao() {
        super(Patient.class);
    }

    // Part A - 2: Join Query for Patients Enrolled in All Therapy Programs (HQL)
    public List<Patient> findPatientsEnrolledInAllPrograms() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT p FROM Patient p WHERE size(p.enrolledPrograms) = (SELECT COUNT(tp) FROM TherapyProgram tp)";
            Query<Patient> query = session.createQuery(hql, Patient.class);
            return query.list();
        }
    }

    // Part A - 4: Create a Method to Retrieve Patients Along with Their Enrolled Therapy Programs
    public List<Patient> findAllPatientsWithEnrolledPrograms() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Using JOIN FETCH to eagerly load the enrolled programs collections in a single query
            String hql = "SELECT DISTINCT p FROM Patient p LEFT JOIN FETCH p.enrolledPrograms";
            Query<Patient> query = session.createQuery(hql, Patient.class);
            return query.list();
        }
    }
    
    public Patient findByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Patient p WHERE p.email = :email";
            Query<Patient> query = session.createQuery(hql, Patient.class);
            query.setParameter("email", email);
            return query.uniqueResult();
        }
    }
}
