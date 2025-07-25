package com.example.exercise_day24.Service;

import com.example.exercise_day24.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    ArrayList<User> users = new ArrayList<>();

    public ArrayList<User> getUsers() {
        return users;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public boolean updateUser(String id, User user) {
        for (User user1 : users) {
            if (user1.getId().equals(id)) {
                int index = users.indexOf(user1);
                users.set(index, user);
                return true;
            }
        }
        return false;
    }

    public boolean deleteUser(String id) {
        for (User user1 : users) {
            if (user1.getId().equals(id)) {
                int index = users.indexOf(user1);
                users.remove(index);
                return true;
            }
        }
        return false;
    }


    public ArrayList<User> searchUsersByName(String keyword) {
        ArrayList<User> result = new ArrayList<>();
        for (User user : users) {
            if (user.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(user);
            }
        }
        return result;
    }

    public ArrayList<User> getUsersByEmailDomain(String domain) {
        ArrayList<User> result = new ArrayList<>();
        for (User user : users) {
            if (user.getEmail().toLowerCase().endsWith("@" + domain.toLowerCase())) {
                result.add(user);
            }
        }
        return result;
    }

    public ArrayList<User> getUsersByRoleSorted(String role) {
        ArrayList<User> result = new ArrayList<>();
        for (User user : users) {
            if (user.getRole().equalsIgnoreCase(role)) {
                result.add(user);
            }
        }
        result.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        return result;
    }

    public String countUsersByRole() {
        int students = 0;
        int teachers = 0;

        for (User user : users) {
            if (user.getRole().equalsIgnoreCase("student")) {
                students++;
            } else if (user.getRole().equalsIgnoreCase("teacher")) {
                teachers++;
            }
        }

        return "Students: " + students + ", Teachers: " + teachers;
    }

}