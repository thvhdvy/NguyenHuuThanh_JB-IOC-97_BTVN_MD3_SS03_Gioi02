package com.example.course_management.controllers;


import com.example.course_management.dto.ApiResponse;
import com.example.course_management.models.Course;
import com.example.course_management.models.Enrollment;
import com.example.course_management.services.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollment>>> getAllEnrollments() {
        ApiResponse<List<Enrollment>> response = enrollmentService.getAllEnrollments();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> getEnrollmentById(@PathVariable int id){
        try
        {
            Enrollment enrollment = enrollmentService.getEnrollmentById(id);
            return new ResponseEntity<>(new ApiResponse<>(true, "Enrollment found", enrollment), HttpStatus.OK);
        }
        catch(RuntimeException e){
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Enrollment>> createEnrollment(@RequestBody Enrollment enrollment){
        try
        {
            Enrollment newEnrollment = enrollmentService.createEnrollment(enrollment);
            return new ResponseEntity<>(new ApiResponse<>(true, "Enrollment created", newEnrollment), HttpStatus.CREATED);
        }
        catch(RuntimeException e){
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> updateEnrollment(@PathVariable int id, @RequestBody Enrollment enrollment){
        try
        {
            Enrollment updatedEnrollment = enrollmentService.updateEnrollment(id, enrollment);
            return new ResponseEntity<>(new ApiResponse<>(true, "Enrollment updated", updatedEnrollment), HttpStatus.OK);
        }
        catch(RuntimeException e){
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> deleteEnrollment(@PathVariable int id){
        try
        {
            Enrollment deletedEnrollment = enrollmentService.deleteEnrollment(id);
            return new ResponseEntity<>(new ApiResponse<>(true, "Enrollment deleted", deletedEnrollment), HttpStatus.OK);
        }
        catch(RuntimeException e){
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }
}
