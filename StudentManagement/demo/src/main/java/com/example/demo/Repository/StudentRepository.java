package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Student;

public interface StudentRepository
        extends JpaRepository<Student, Integer> {

    List<Student> findByDepartment(String department);

    List<Student> findByFeeStatus(String feeStatus);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, int id);
}