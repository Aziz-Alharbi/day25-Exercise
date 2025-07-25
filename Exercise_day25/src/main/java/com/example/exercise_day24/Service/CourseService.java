package com.example.exercise_day24.Service;


import com.example.exercise_day24.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {



    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public boolean updateCourse(String id, Course course) {
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                int index = courses.indexOf(c);
                courses.set(index, course);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCourse(String id) {
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                int index = courses.indexOf(c);
                courses.remove(index);
                return true;
            }
        }
        return false;
    }


    public ArrayList<Course> searchCoursesByTitle(String keyword) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course course : courses) {
            if (course.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(course);
            }
        }
        return result;
    }

    public int countCoursesByTeacher(String teacherId) {
        int count = 0;
        for (Course course : courses) {
            if (course.getTeacherId().equalsIgnoreCase(teacherId)) {
                count++;
            }
        }
        return count;
    }

    public ArrayList<Course> filterByDescriptionLength(int minLength) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course course : courses) {
            if (course.getDescription().length() >= minLength) {
                result.add(course);
            }
        }
        return result;
    }

    public ArrayList<Course> getCoursesSortedByTitle() {
        ArrayList<Course> sorted = new ArrayList<>(courses);
        sorted.sort((a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle()));
        return sorted;
    }



}
