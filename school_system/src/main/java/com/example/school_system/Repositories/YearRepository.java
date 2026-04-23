package com.example.school_system.Repositories;

import com.example.school_system.Entity.Year;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface YearRepository extends JpaRepository<Year,Long> {
}
