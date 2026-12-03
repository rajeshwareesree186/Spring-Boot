package com.example.demo.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.PatientDAO;
import com.example.demo.Entity.Patient;

@Service
public class PatientService {

    private final PatientDAO dao;

    public PatientService(PatientDAO dao) {
        this.dao = dao;
    }

    public Patient addPatient(Patient patient) {

        if (patient.getPatientName() == null ||
            patient.getPatientName().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Patient name is required");
        }

        if (patient.getAge() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Age must be greater than zero");
        }

        if (patient.getStatus() == null ||
            patient.getStatus().isBlank()) {
            patient.setStatus("ADMITTED");
        }

        return dao.save(patient);
    }

    public List<Patient> getAllPatients() {
        return dao.getAll();
    }

    public Patient getPatientById(int id) {
        return dao.getById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Patient not found"));
    }

    public Patient updatePatient(int id, Patient patient) {

        Patient oldPatient = getPatientById(id);

        oldPatient.setPatientName(patient.getPatientName());
        oldPatient.setAge(patient.getAge());
        oldPatient.setGender(patient.getGender());
        oldPatient.setPhoneNumber(patient.getPhoneNumber());
        oldPatient.setDisease(patient.getDisease());
        oldPatient.setDoctorName(patient.getDoctorName());
        oldPatient.setAdmissionDate(patient.getAdmissionDate());
        oldPatient.setStatus(patient.getStatus());

        return dao.save(oldPatient);
    }

    public String deletePatient(int id) {

        getPatientById(id);

        dao.delete(id);

        return "Patient deleted successfully";
    }

    public List<Patient> searchByName(String name) {
        return dao.getByName(name);
    }

    public List<Patient> searchByDisease(String disease) {
        return dao.getByDisease(disease);
    }

    public List<Patient> searchByStatus(String status) {
        return dao.getByStatus(status);
    }
}