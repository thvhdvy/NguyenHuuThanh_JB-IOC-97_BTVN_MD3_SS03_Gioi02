package com.example.course_management.repositories;

import com.example.course_management.models.Enrollment;
import com.example.course_management.models.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InstructorRepository {
    private final List<Instructor> instructors;
    private final EnrollmentRepository enrollmentRepository;

    public InstructorRepository(EnrollmentRepository enrollmentRepository) {
        instructors = new ArrayList<>();

        instructors.add(new Instructor(1, "Nguyen Van A", "a@gmail.com"));
        instructors.add(new Instructor(2, "Nguyen Cao B", "b@gmail.com"));
        instructors.add(new Instructor(3, "Nguyen Thi C", "c@gmail.com"));
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Optional<Instructor> findById(int id) {
        return instructors.stream().filter(course -> course.getId() == id).findFirst();
    }

    public Instructor save(Instructor instructor) {
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(int id, Instructor instructor) {
        Instructor updatedInstructor = findById(id).orElseThrow(() -> new RuntimeException("Instructor not found"));

        updatedInstructor.setName(instructor.getName());
        updatedInstructor.setEmail(instructor.getEmail());

        return updatedInstructor;
    }

    public Instructor deleteById(int id) {
        Instructor deletedInstructor = findById(id).orElseThrow(() -> new RuntimeException("Instructor not found"));
        if(enrollmentRepository.findById(deletedInstructor.getId()).isPresent()) {
            throw new RuntimeException("Enrollment with Course ID existed");
        }
        instructors.remove(deletedInstructor);
        return deletedInstructor;
    }
}

