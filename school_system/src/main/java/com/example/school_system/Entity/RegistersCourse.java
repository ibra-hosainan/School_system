package com.example.school_system.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "registerscourse")
public class RegistersCourse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long registerId;

    @ManyToOne
    @JoinColumn(name = "student_id")
    @JsonIgnoreProperties("registrations")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "class_id")
    @JsonIgnoreProperties("registrations")
    private ClassEntity clazz;

    @ManyToOne
    @JoinColumn(name = "grade_id")
    @JsonIgnoreProperties("registrations")
    private Grade grade;

    @OneToMany(mappedBy = "registration")
    @JsonIgnoreProperties("registration")
    private List<Attendance> attendanceRecords;
}
