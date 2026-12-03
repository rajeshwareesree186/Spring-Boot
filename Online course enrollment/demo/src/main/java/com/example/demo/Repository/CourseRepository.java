package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByCourseName(String courseName);

    List<Course> findByCategory(String category);

    List<Course> findByInstructorName(String instructorName);

    List<Course> findByStatus(String status);
}