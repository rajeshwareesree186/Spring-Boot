package com.example.demo.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.EmployeeDAO;
import com.example.demo.Entity.Employee;

@Service
public class EmployeeService {

    public final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    public Employee addEmployee(Employee employee) {

        if (employee.getSalary() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Salary must be greater than zero");
        }

        if (dao.emailExists(employee.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        return dao.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return dao.getAll();
    }

    public Employee getEmployeeById(int id) {

        return dao.getById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Employee not found"));
    }

    public Employee updateEmployee(int id, Employee employee) {

        Employee oldEmployee = getEmployeeById(id);

        if (employee.getSalary() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Salary must be greater than zero");
        }

        if (dao.emailExistsForOtherEmployee(employee.getEmail(), id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        employee.setId(id);

        return dao.save(employee);
    }

    public String deleteEmployee(int id) {

        getEmployeeById(id);

        dao.delete(id);

        return "Employee deleted successfully";
    }

    public List<Employee> getByDepartment(String department) {
        return dao.getByDepartment(department);
    }

    public List<Employee> getByDesignation(String designation) {
        return dao.getByDesignation(designation);
    }

    public List<Employee> getBySalary(double amount) {
        return dao.getBySalary(amount);
    }
}