package com.example.school_system.Repositories;

import com.example.school_system.Entity.YearAndCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface YearAndCourseRepository extends JpaRepository<YearAndCourse,Long> {
}
