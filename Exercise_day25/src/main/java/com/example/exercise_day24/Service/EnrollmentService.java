package com.example.exercise_day24.Service;


import com.example.exercise_day24.Model.Enrollment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class EnrollmentService {

    ArrayList<Enrollment> enrollments = new ArrayList<>();

    public ArrayList<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public boolean updateEnrollment(String id, Enrollment enrollment) {
        for (Enrollment e : enrollments) {
            if (e.getId().equals(id)) {
                int index = enrollments.indexOf(e);
                enrollments.set(index, enrollment);
                return true;
            }
        }
        return false;
    }

    public boolean deleteEnrollment(String id) {
        for (Enrollment e : enrollments) {
            if (e.getId().equals(id)) {
                enrollments.remove(e);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Enrollment> getEnrollmentsByUser(String userId) {
        ArrayList<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getUserId().equalsIgnoreCase(userId)) {
                result.add(e);
            }
        }
        return result;
    }

    public boolean isUserEnrolled(String userId, String courseId) {
        for (Enrollment e : enrollments) {
            if (e.getUserId().equals(userId) && e.getCourseId().equals(courseId)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<String> getUsersByCourse(String courseId) {
        ArrayList<String> userIds = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getCourseId().equals(courseId)) {
                userIds.add(e.getUserId());
            }
        }
        return userIds;
    }

    public int countEnrollmentsByCourse(String courseId) {
        int count = 0;
        for (Enrollment e : enrollments) {
            if (e.getCourseId().equals(courseId)) {
                count++;
            }
        }
        return count;
    }

    public boolean addEnrollmentIfNotExists(Enrollment enrollment) {
        for (Enrollment e : enrollments) {
            if (e.getUserId().equals(enrollment.getUserId()) &&
                    e.getCourseId().equals(enrollment.getCourseId())) {
                return false; // already enrolled
            }
        }
        enrollments.add(enrollment);
        return true;
    }

}

