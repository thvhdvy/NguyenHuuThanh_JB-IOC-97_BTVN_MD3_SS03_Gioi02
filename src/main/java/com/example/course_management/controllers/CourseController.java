package com.example.course_management.controllers;

import com.example.course_management.dto.ApiResponse;
import com.example.course_management.models.Course;
import com.example.course_management.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> findAllCourses() {
        ApiResponse<List<Course>> response = courseService.getAllCourses();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> findCourseById(@PathVariable int id){
        try
        {
            Course course = courseService.getCourseById(id);
            return new ResponseEntity<>(new ApiResponse<>(true, "Course found", course), HttpStatus.OK);
        }
        catch(RuntimeException e)
        {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody Course course){
        try
        {
            Course newCourse = courseService.createCourse(course);
            return new ResponseEntity<>(new ApiResponse<>(true, "Course created", newCourse), HttpStatus.CREATED);
        }
        catch(RuntimeException e)
        {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable int id, @RequestBody Course course){
        try
        {
            Course updatedCourse = courseService.updateCourse(id, course);
            return new ResponseEntity<>(new ApiResponse<>(true, "Course updated", updatedCourse), HttpStatus.OK);
        }
        catch(RuntimeException e)
        {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourse(@PathVariable int id){
        try
        {
            Course deletedCourse = courseService.deleteCourse(id);
            return new ResponseEntity<>(new ApiResponse<>(true, "Course deleted", deletedCourse), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

}

