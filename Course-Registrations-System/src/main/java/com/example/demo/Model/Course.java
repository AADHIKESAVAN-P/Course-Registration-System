package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@Entity
@AllArgsConstructor
public class Course
{
    @Id
    private String courseId;
    private String course;
    private String trainee;
    private int durationInWeek;
    private long fees;

    public Course(){}

}
