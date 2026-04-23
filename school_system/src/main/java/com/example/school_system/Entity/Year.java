package com.example.school_system.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Table(name = "year")
public class Year {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long yearId;
    private String yearName;

    @OneToMany(mappedBy = "year")
    private List<YearAndCourse> yearAndCourses;
}
