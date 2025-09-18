package com.example.project.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="enrollment")
@Data

public class enrollment {
    @Id         
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")      
    private int id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private student student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private course course;
}
