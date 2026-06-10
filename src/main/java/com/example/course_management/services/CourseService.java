package com.example.course_management.services;


import com.example.course_management.dto.ApiResponse;
import com.example.course_management.models.Course;
import com.example.course_management.models.Instructor;
import com.example.course_management.repositories.CourseRepository;
import com.example.course_management.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;


    @Autowired
    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    public ApiResponse<List<Course>> getAllCourses(){

        List<Course> courseList = courseRepository.findAll();

        return new ApiResponse<>(true, "Get courses successfully", courseList);
    }

    public Course getCourseById(int id){
        return courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public Course createCourse(Course course){
        // check id
        if(courseRepository.findById(course.getId()).isPresent()){
            throw new RuntimeException("Course ID already exists");
        }
        // sua optional ben instructor xong qua day lai:
        if(instructorRepository.findById(course.getInstructorId()).isEmpty())
        {
            throw new RuntimeException("Instructor ID not found");
        }
        return courseRepository.save(course);
    }

    public Course updateCourse(int id, Course course){
        return courseRepository.update(id, course);
    }

    public Course deleteCourse(int id){
        return courseRepository.deleteById(id);
    }
}
