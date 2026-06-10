package com.example.course_management.controllers;


import com.example.course_management.dto.ApiResponse;
import com.example.course_management.models.Instructor;
import com.example.course_management.services.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors() {
        ApiResponse<List<Instructor>> response = instructorService.getAllInstructors();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable int id) {
        try
        {
            Instructor instructor = instructorService.getInstructorById(id);
            return new ResponseEntity<>(new ApiResponse<>(true, "Instructor found", instructor), HttpStatus.OK);
        }
        catch (RuntimeException e)
        {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(@RequestBody Instructor instructor){
        try
        {
            Instructor newInstructor = instructorService.createInstructor(instructor);
            return new ResponseEntity<>(new ApiResponse<>(true, "Instructor created", newInstructor), HttpStatus.CREATED);
        }
        catch (RuntimeException e)
        {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructor(@PathVariable int id, @RequestBody Instructor instructor){
        try
        {
            Instructor updatedInstructor = instructorService.updateInstructor(id, instructor);
            return new ResponseEntity<>(new ApiResponse<>(true, "Instructor found", updatedInstructor), HttpStatus.OK);
        }
        catch (RuntimeException e)
        {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructor(@PathVariable int id){
        try
        {
            Instructor deletedInstructor = instructorService.deleteInstructor(id);
            return new ResponseEntity<>(new ApiResponse<>(true, "Instructor found", deletedInstructor), HttpStatus.OK);
        }
        catch (RuntimeException e)
        {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }
}
