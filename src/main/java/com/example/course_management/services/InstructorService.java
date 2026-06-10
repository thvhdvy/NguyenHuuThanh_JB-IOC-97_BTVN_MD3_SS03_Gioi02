package com.example.course_management.services;


import com.example.course_management.dto.ApiResponse;
import com.example.course_management.models.Enrollment;
import com.example.course_management.models.Instructor;
import com.example.course_management.repositories.EnrollmentRepository;
import com.example.course_management.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {
    private final InstructorRepository instructorRepository;

    @Autowired
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public ApiResponse<List<Instructor>> getAllInstructors(){
        List<Instructor> instructors = instructorRepository.findAll();
        return new ApiResponse<>(true, "Get all instructors", instructors);
    }

    public Instructor getInstructorById(int id){
        return instructorRepository.findById(id).orElseThrow(() -> new RuntimeException("Instructor not found"));
    }

    public Instructor createInstructor(Instructor instructor){
        if(instructorRepository.findById(instructor.getId()).isPresent())
        {
            throw new RuntimeException("Instructor already exists");
        }
        return instructorRepository.save(instructor);
    }

    public Instructor updateInstructor(int id, Instructor instructor){
        if(instructorRepository.findById(id).isEmpty())
        {
            throw new RuntimeException("Instructor not found");
        }
        return instructorRepository.update(id, instructor);
    }

    public Instructor deleteInstructor(int id){
        return instructorRepository.deleteById(id);
    }
}
