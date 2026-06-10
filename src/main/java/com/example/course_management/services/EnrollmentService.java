package com.example.course_management.services;


import com.example.course_management.dto.ApiResponse;
import com.example.course_management.models.Course;
import com.example.course_management.models.Enrollment;
import com.example.course_management.repositories.CourseRepository;
import com.example.course_management.repositories.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public EnrollmentService(EnrollmentRepository enrollmentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
    }

    public ApiResponse<List<Enrollment>> getAllEnrollments(){
        List<Enrollment> enrollmentList = enrollmentRepository.findAll();
        return new ApiResponse<>(true, "Get enrollments successfully", enrollmentList);
    }

    public Enrollment getEnrollmentById(int id){
        return enrollmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found"));
    }

    public Enrollment createEnrollment(Enrollment enrollment){
        // check trung id
        if (enrollmentRepository.findById(enrollment.getId()).isPresent())
        {
            throw new RuntimeException("Enrollment already exists");
        }
        // check courseId
        if (courseRepository.findById(enrollment.getCourseId()).isEmpty())
        {
            throw new RuntimeException("Course not found");
        }

        return enrollmentRepository.save(enrollment);
    }

    public Enrollment updateEnrollment(int id, Enrollment enrollment){
        if(enrollmentRepository.findById(id).isEmpty())
        {
            throw new RuntimeException("Enrollment not found");
        }
        return enrollmentRepository.update(id, enrollment);
    }

    public Enrollment deleteEnrollment(int id){
        return enrollmentRepository.deleteById(id);
    }
}
