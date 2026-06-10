package com.example.course_management.repositories;

import com.example.course_management.models.Course;
import com.example.course_management.models.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EnrollmentRepository {
    private final List<Enrollment> enrollments;

    public EnrollmentRepository() {
        enrollments = new ArrayList<>();
        enrollments.add(new Enrollment(1, "Hoc Sinh X", 3));
        enrollments.add(new Enrollment(2, "Hoc Sinh Y", 2));
        enrollments.add(new Enrollment(3, "Hoc Sinh Z", 1));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Optional<Enrollment> findById(int id) {
        return enrollments.stream().filter(course -> course.getId() == id).findFirst();
    }

    public Enrollment save(Enrollment enrollment) {
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(int id, Enrollment enrollment) {
        Enrollment updatedEnrollment = findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found"));

        updatedEnrollment.setStudentName(enrollment.getStudentName());
        updatedEnrollment.setCourseId(enrollment.getCourseId());

        return updatedEnrollment;
    }

    public Enrollment deleteById(int id) {
        Enrollment deletedEnrollment = findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found"));
        enrollments.remove(deletedEnrollment);
        return deletedEnrollment;
    }
}
