package com.example.course_management.repositories;


import com.example.course_management.models.Course;
import com.example.course_management.models.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {

    private final List<Course> courses;

    public CourseRepository() {
        courses = new ArrayList<>();
        courses.add(new Course(1, "Java Basic", "ACTIVE", 1));
        courses.add(new Course(2, "Python Basic", "ACTIVE", 2));
        courses.add(new Course(3, "C# Basic", "ACTIVE", 3));
        courses.add(new Course(4, "HTML CSS", "ACTIVE", 1));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(int id) {
        return courses.stream().filter(course -> course.getId() == id).findFirst();
    }

    public Course save(Course course) {
        courses.add(course);
        return course;
    }

    public Course update(int id, Course course) {
        Course updatedCourse = findById(id).orElseThrow(() -> new RuntimeException("Course not found"));

        updatedCourse.setTitle(course.getTitle());
        updatedCourse.setStatus(course.getStatus());
        updatedCourse.setInstructorId(course.getInstructorId());

        return updatedCourse;
    }

    public Course deleteById(int id) {
        Course deletedCourse = findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
        courses.remove(deletedCourse);
        return deletedCourse;
    }
}
