package com.example.demo.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.CourseDAO;
import com.example.demo.Entity.Course;

@Service
public class CourseService {

    private final CourseDAO dao;

    public CourseService(CourseDAO dao) {
        this.dao = dao;
    }

    public Course addCourse(Course course) {

        validateCourse(course);

        if (course.getStatus() == null ||
            course.getStatus().isBlank()) {
            course.setStatus("ACTIVE");
        }

        return dao.save(course);
    }

    public List<Course> getAllCourses() {
        return dao.getAll();
    }

    public Course getCourseById(int id) {

        return dao.getById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Course not found"));
    }

    public Course updateCourse(int id, Course course) {

        Course oldCourse = getCourseById(id);

        validateCourse(course);

        oldCourse.setCourseName(course.getCourseName());
        oldCourse.setInstructorName(course.getInstructorName());
        oldCourse.setCategory(course.getCategory());
        oldCourse.setDescription(course.getDescription());
        oldCourse.setDuration(course.getDuration());
        oldCourse.setPrice(course.getPrice());
        oldCourse.setStatus(course.getStatus());

        return dao.save(oldCourse);
    }

    public String deleteCourse(int id) {

        getCourseById(id);

        dao.delete(id);

        return "Course deleted successfully";
    }

    public List<Course> searchByName(String name) {
        return dao.getByName(name);
    }

    public List<Course> searchByCategory(String category) {
        return dao.getByCategory(category);
    }

    public List<Course> searchByInstructor(String instructor) {
        return dao.getByInstructor(instructor);
    }

    public List<Course> searchByStatus(String status) {
        return dao.getByStatus(status);
    }

    private void validateCourse(Course course) {

        if (course.getCourseName() == null ||
            course.getCourseName().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Course name is required");
        }

        if (course.getPrice() < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Price cannot be negative");
        }

        if (course.getDuration() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Duration must be greater than zero");
        }
    }
}