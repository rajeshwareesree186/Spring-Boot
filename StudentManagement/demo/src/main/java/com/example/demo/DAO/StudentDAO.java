package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Student;
import com.example.demo.Repository.StudentRepository;

@Repository
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    public Student save(Student student) {
        return repository.save(student);
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Optional<Student> getById(int id) {
        return repository.findById(id);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }

    public List<Student> getByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    public List<Student> getByFeeStatus(String status) {
        return repository.findByFeeStatus(status);
    }

    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }

    public boolean emailExistsForOtherStudent(String email, int id) {
        return repository.existsByEmailAndIdNot(email, id);
    }
}