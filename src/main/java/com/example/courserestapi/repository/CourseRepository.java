package com.example.courserestapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.courserestapi.model.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByTitleContainingIgnoreCase(String title);

}