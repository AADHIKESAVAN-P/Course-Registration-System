package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.security.PrivateKey;
@Entity
@Data
public class CourseRegistry
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String emailId;
    private String courseName;
    private long fees;

    public CourseRegistry(String name, String emailId, String courseName,long fees) {
        this.name = name;
        this.emailId = emailId;
        this.courseName = courseName;
        this.fees = fees;
    }
    public CourseRegistry(){}
}
