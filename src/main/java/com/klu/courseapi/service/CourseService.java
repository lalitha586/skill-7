package com.klu.courseapi.service;

import com.klu.courseapi.entity.Course;
import java.util.List;

public interface CourseService {

    Course addCourse(Course course);

    Course updateCourse(int id, Course course);

    void deleteCourse(int id);

    List<Course> getAllCourses();

    Course getCourseById(int id);

    List<Course> searchByTitle(String title);
}