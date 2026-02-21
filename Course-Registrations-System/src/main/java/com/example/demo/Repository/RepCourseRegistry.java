package com.example.demo.Repository;

import com.example.demo.Model.CourseRegistry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepCourseRegistry extends JpaRepository<CourseRegistry,Integer> {
}
