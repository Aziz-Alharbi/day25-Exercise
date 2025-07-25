package com.example.exercise_day24.Controller;


import com.example.exercise_day24.Api.ApiResponse;
import com.example.exercise_day24.Model.Enrollment;
import com.example.exercise_day24.Service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/enrollment")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/get")
    public ResponseEntity<?> getEnrollments() {
        return ResponseEntity.status(200).body(enrollmentService.getEnrollments());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEnrollment(@Valid @RequestBody Enrollment enrollment, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        enrollmentService.addEnrollment(enrollment);
        return ResponseEntity.status(200).body(new ApiResponse("Enrollment added successfully!"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEnrollment(@Valid @RequestBody Enrollment enrollment, @PathVariable String id, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        boolean updated = enrollmentService.updateEnrollment(id, enrollment);
        if (updated) {
            return ResponseEntity.status(200).body(new ApiResponse("Enrollment updated successfully!"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Enrollment not found!"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEnrollment(@PathVariable String id) {
        boolean deleted = enrollmentService.deleteEnrollment(id);
        if (deleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Enrollment deleted successfully!"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Enrollment not found!"));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getEnrollmentsByUser(@PathVariable String userId) {
        return ResponseEntity.status(200).body(enrollmentService.getEnrollmentsByUser(userId));
    }

    // Check if a user is enrolled in a course
    @GetMapping("/check/{userId}/{courseId}")
    public ResponseEntity<?> isUserEnrolled(@PathVariable String userId, @PathVariable String courseId) {
        return ResponseEntity.status(200).body(enrollmentService.isUserEnrolled(userId, courseId));
    }

    // Get all users enrolled in a course
    @GetMapping("/course-users/{courseId}")
    public ResponseEntity<?> getUsersByCourse(@PathVariable String courseId) {
        return ResponseEntity.status(200).body(enrollmentService.getUsersByCourse(courseId));
    }

    // Count enrollments for a course
    @GetMapping("/count/{courseId}")
    public ResponseEntity<?> countEnrollmentsByCourse(@PathVariable String courseId) {
        return ResponseEntity.status(200).body(enrollmentService.countEnrollmentsByCourse(courseId));
    }

    // Add enrollment only if not already enrolled
    @PostMapping("/add-safe")
    public ResponseEntity<?> addEnrollmentIfNotExists(@Valid @RequestBody Enrollment enrollment, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        boolean added = enrollmentService.addEnrollmentIfNotExists(enrollment);
        if (added) {
            return ResponseEntity.status(200).body(new ApiResponse("Enrollment added successfully!"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User is already enrolled in this course!"));
    }

}
