package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.demo.Entity.Course;
import com.example.demo.Repository.CourseRepository;

@Component
public class CourseDAO {

    private final CourseRepository repository;

    public CourseDAO(CourseRepository repository) {
        this.repository = repository;
    }

    public Course save(Course course) {
        return repository.save(course);
    }

    public List<Course> getAll() {
        return repository.findAll();
    }

    public Optional<Course> getById(int id) {
        return repository.findById(id);
    }

    public List<Course> getByName(String name) {
        return repository.findByCourseName(name);
    }

    public List<Course> getByCategory(String category) {
        return repository.findByCategory(category);
    }

    public List<Course> getByInstructor(String instructor) {
        return repository.findByInstructorName(instructor);
    }

    public List<Course> getByStatus(String status) {
        return repository.findByStatus(status);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}