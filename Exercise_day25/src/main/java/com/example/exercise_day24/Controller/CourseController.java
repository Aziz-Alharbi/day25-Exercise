package com.example.exercise_day24.Controller;


import com.example.exercise_day24.Model.Course;
import com.example.exercise_day24.Service.CourseService;
import com.example.exercise_day24.Api.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService = courseService;
    }

    @GetMapping("/get")
    public ResponseEntity<?> getCourses(){
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@Valid @RequestBody Course course, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully!"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@Valid @RequestBody Course course, @PathVariable String id, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        boolean updated = courseService.updateCourse(id, course);
        if(updated){
            return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully!"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found!"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id){
        boolean deleted = courseService.deleteCourse(id);
        if(deleted){
            return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully!"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found!"));
    }



    // Search courses by title keyword
    @GetMapping("/search-title/{keyword}")
    public ResponseEntity<?> searchCoursesByTitle(@PathVariable String keyword) {
        return ResponseEntity.status(200).body(courseService.searchCoursesByTitle(keyword));
    }

    // Count courses by teacher ID
    @GetMapping("/count-teacher/{teacherId}")
    public ResponseEntity<?> countCoursesByTeacher(@PathVariable String teacherId) {
        return ResponseEntity.status(200).body(courseService.countCoursesByTeacher(teacherId));
    }

    // Filter courses by description length
    @GetMapping("/filter-description/{minLength}")
    public ResponseEntity<?> filterByDescriptionLength(@PathVariable int minLength) {
        return ResponseEntity.status(200).body(courseService.filterByDescriptionLength(minLength));
    }

    // Get all courses sorted by title
    @GetMapping("/sorted-title")
    public ResponseEntity<?> getCoursesSortedByTitle() {
        return ResponseEntity.status(200).body(courseService.getCoursesSortedByTitle());
    }

}
