package com.example.demo.Service;

import com.example.demo.Model.Course;
import com.example.demo.Model.CourseRegistry;
import com.example.demo.Repository.RepCourseRegistry;
import com.example.demo.Repository.RepoCourse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCourse {

    @Autowired
    RepoCourse repoCourse;

    @Autowired
    RepCourseRegistry repCourseRegistry;

    public List<Course> getAllCourse()
    {
        return repoCourse.findAll();
    }

    public List<CourseRegistry> enrolledCourse()
    {
        return repCourseRegistry.findAll();
    }

    public void courseReg(String name, String emailID, String courseName,long fees)
    {
        CourseRegistry courseRegistry = new CourseRegistry(name,emailID,courseName,fees);
        repCourseRegistry.save(courseRegistry);

    }
}
