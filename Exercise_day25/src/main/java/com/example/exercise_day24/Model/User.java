package com.example.exercise_day24.Model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Data
public class User {
    private String id;

    @NotNull(message = "Name is required")
    private String name;

    @Email(message = "Invalid email")
    private String email;

    @Pattern(regexp = "student|teacher", message = "Role must be 'student' or 'teacher'")
    private String role;



    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public @NotNull(message = "Name is required") String getName() {
        return name;
    }

    public void setName(@NotNull(message = "Name is required") String name) {
        this.name = name;
    }

    public @Email(message = "Invalid email") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Invalid email") String email) {
        this.email = email;
    }

    public @Pattern(regexp = "student|teacher", message = "Role must be 'student' or 'teacher'") String getRole() {
        return role;
    }

    public void setRole(@Pattern(regexp = "student|teacher", message = "Role must be 'student' or 'teacher'") String role) {
        this.role = role;
    }
}
