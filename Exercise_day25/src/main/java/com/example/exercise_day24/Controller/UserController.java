package com.example.exercise_day24.Controller;


import com.example.exercise_day24.Api.ApiResponse;
import com.example.exercise_day24.Model.User;
import com.example.exercise_day24.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/get")
    public ResponseEntity<?> getUsers() {
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added successfully!"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@Valid @RequestBody User user, @PathVariable String id, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        boolean updated = userService.updateUser(id, user);
        if (updated) {
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully!"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found!"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully!"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found!"));
    }

    // Search users by name keyword
    @GetMapping("/search-name/{keyword}")
    public ResponseEntity<?> searchUsersByName(@PathVariable String keyword) {
        return ResponseEntity.status(200).body(userService.searchUsersByName(keyword));
    }

    // Get users by email domain
    @GetMapping("/email-domain/{domain}")
    public ResponseEntity<?> getUsersByEmailDomain(@PathVariable String domain) {
        return ResponseEntity.status(200).body(userService.getUsersByEmailDomain(domain));
    }

    // Get users by role sorted by name
    @GetMapping("/sorted-role/{role}")
    public ResponseEntity<?> getUsersByRoleSorted(@PathVariable String role) {
        return ResponseEntity.status(200).body(userService.getUsersByRoleSorted(role));
    }

    // Count users by role
    @GetMapping("/count-roles")
    public ResponseEntity<?> countUsersByRole() {
        return ResponseEntity.status(200).body(userService.countUsersByRole());
    }
}