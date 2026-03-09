package com.klu.courseapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.courseapi.entity.Course;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByTitleContainingIgnoreCase(String title);

}