package com.example.school_system.Dto.YearAndCourse;

public record YearAndCourseDTO(
        Long id,
        Long yearId,
        String yearName,
        Long courseId,
        String courseName
) {}
