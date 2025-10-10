package com.student.management.service;

import java.util.List;
import java.util.Optional;

import com.student.management.model.Course;

public interface CourseService {
    List<Course> getAllCourses();
    Optional<Course> getCourseById(Long id);
    Course saveCourse(Course course);
    Course updateCourse(Long id, Course course);
    void deleteCourse(Long id);
}
