package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

    List<Patient> findByPatientName(String patientName);

    List<Patient> findByDisease(String disease);

    List<Patient> findByStatus(String status);
}