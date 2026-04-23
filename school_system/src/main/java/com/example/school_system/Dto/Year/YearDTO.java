package com.example.school_system.Dto.Year;

import com.example.school_system.Dto.YearAndCourse.YearAndCourseDTO;

import java.util.List;

public record YearDTO(
        Long yearId,
        String yearName,
        List<YearAndCourseDTO> courses
) {}
