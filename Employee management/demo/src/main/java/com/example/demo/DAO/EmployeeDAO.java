package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Employee;
import com.example.demo.Repository.EmployeeRepository;

@Repository
public class EmployeeDAO {

    public final EmployeeRepository repo;

    public EmployeeDAO(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee save(Employee employee) {
        return repo.save(employee);
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Optional<Employee> getById(int id) {
        return repo.findById(id);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

    public List<Employee> getByDepartment(String department) {
        return repo.findByDepartment(department);
    }

    public List<Employee> getByDesignation(String designation) {
        return repo.findByDesignation(designation);
    }

    public List<Employee> getBySalary(double amount) {
        return repo.findBySalaryGreaterThan(amount);
    }

    public boolean emailExists(String email) {
        return repo.existsByEmail(email);
    }

    public boolean emailExistsForOtherEmployee(String email, int id) {
        return repo.existsByEmailAndIdNot(email, id);
    }
}