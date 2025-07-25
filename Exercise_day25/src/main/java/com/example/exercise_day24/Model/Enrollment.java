package com.example.exercise_day24.Model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class Enrollment {

    private String id;

    @NotNull(message = "User ID is required")
    private String userId;

    @NotNull(message = "Course ID is required")
    private String courseId;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public @NotNull(message = "User ID is required") String getUserId() {
        return userId;
    }

    public void setUserId(@NotNull(message = "User ID is required") String userId) {
        this.userId = userId;
    }

    public @NotNull(message = "Course ID is required") String getCourseId() {
        return courseId;
    }

    public void setCourseId(@NotNull(message = "Course ID is required") String courseId) {
        this.courseId = courseId;
    }
}