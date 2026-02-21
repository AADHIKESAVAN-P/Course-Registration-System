package com.example.demo.Controller;

import com.example.demo.Model.Course;
import com.example.demo.Model.CourseRegistry;
import com.example.demo.Service.ServiceCourse;
import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class ControllerCourse
{
    @Autowired
    ServiceCourse serviceCourse;

    @GetMapping("/courses")
    public List<Course> getAllCourse()
    {
        return serviceCourse.getAllCourse();
    }

    @GetMapping("/course/enrolled")
    public List<CourseRegistry> enrolledCourse()
    {
        return serviceCourse.enrolledCourse();
    }
    @PostMapping("/course/register")
    public String courseReg(@RequestParam("name")String name,
                            @RequestParam("emailId")String emailID,
                            @RequestParam("courseName")String courseName,
                            @RequestParam(value = "fees", required = false, defaultValue = "0") long fees)
    {

          serviceCourse.courseReg(name, emailID, courseName,fees);

           return "Hey "+name+" You Successfully Registered Your "+courseName+" course";
    }

}
