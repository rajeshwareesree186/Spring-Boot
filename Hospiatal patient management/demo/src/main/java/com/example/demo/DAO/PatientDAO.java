package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.demo.Entity.Patient;
import com.example.demo.Repository.PatientRepository;

@Component
public class PatientDAO {

    private final PatientRepository repository;

    public PatientDAO(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient save(Patient patient) {
        return repository.save(patient);
    }

    public List<Patient> getAll() {
        return repository.findAll();
    }

    public Optional<Patient> getById(int id) {
        return repository.findById(id);
    }

    public List<Patient> getByName(String name) {
        return repository.findByPatientName(name);
    }

    public List<Patient> getByDisease(String disease) {
        return repository.findByDisease(disease);
    }

    public List<Patient> getByStatus(String status) {
        return repository.findByStatus(status);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}