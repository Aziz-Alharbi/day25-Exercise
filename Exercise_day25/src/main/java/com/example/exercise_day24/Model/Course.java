package com.example.exercise_day24.Model;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class Course {

    private String id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Teacher ID is required")
    private String teacherId;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public @NotBlank(message = "Title is required") String getTitle() {
        return title;
    }

    public void setTitle(@NotBlank(message = "Title is required") String title) {
        this.title = title;
    }

    public @NotBlank(message = "Description is required") String getDescription() {
        return description;
    }

    public void setDescription(@NotBlank(message = "Description is required") String description) {
        this.description = description;
    }

    public @NotBlank(message = "Teacher ID is required") String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(@NotBlank(message = "Teacher ID is required") String teacherId) {
        this.teacherId = teacherId;
    }
}

