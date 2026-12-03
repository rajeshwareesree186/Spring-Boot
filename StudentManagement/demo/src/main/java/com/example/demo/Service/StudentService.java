package com.example.demo.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Entity.Student;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public Student addStudent(Student student) {

        if (dao.emailExists(student.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        return dao.save(student);
    }

    public List<Student> getAllStudents() {
        return dao.getAll();
    }

    public Student getStudentById(int id) {
        return dao.getById(id).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Student not found"));
    }

    public Student updateStudent(int id, Student student) {

        getStudentById(id);

        if (dao.emailExistsForOtherStudent(student.getEmail(), id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        student.setId(id);

        return dao.save(student);
    }

    public void deleteStudent(int id) {
        getStudentById(id);
        dao.delete(id);
    }

    public List<Student> getByDepartment(String department) {
        return dao.getByDepartment(department);
    }

    public List<Student> getByFeeStatus(String status) {
        return dao.getByFeeStatus(status);
    }
}