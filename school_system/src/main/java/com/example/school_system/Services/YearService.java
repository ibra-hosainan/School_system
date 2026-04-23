package com.example.school_system.Services;

import com.example.school_system.Dto.YearAndCourse.YearAndCourseDTO;
import com.example.school_system.Dto.Year.YearDTO;
import com.example.school_system.Dto.Year.YearInputDTO;
import com.example.school_system.Entity.Year;
import com.example.school_system.Repositories.YearRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class YearService {

    @Autowired
    private YearRepository yearRepository;

    public List<YearDTO> getAll() {
        return yearRepository.findAll().stream()
                .map(this::mapToDTO)
                .toList();
    }

    public YearDTO getById(Long id) {
        Year year = yearRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Year not found"));
        return mapToDTO(year);
    }

    public YearDTO create(@NonNull YearInputDTO input) {
        Year year = new Year();
        year.setYearName(input.yearName());
        return mapToDTO(yearRepository.save(year));
    }

    public YearDTO update(Long id, @NonNull YearInputDTO input) {
        Year year = yearRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Year not found"));
        year.setYearName(input.yearName());
        return mapToDTO(yearRepository.save(year));
    }

    public void delete(Long id) {
        yearRepository.deleteById(id);
    }


    private @NonNull YearDTO mapToDTO(@NonNull Year year) {

        List<YearAndCourseDTO> courseDtos = (year.getYearAndCourses() == null) ? List.of() :
                year.getYearAndCourses().stream()
                        .map(yc -> new YearAndCourseDTO(
                                yc.getId(),
                                yc.getYear().getYearId(),
                                yc.getYear().getYearName(),
                                yc.getCourse().getCourseId(),
                                yc.getCourse().getCourseName()
                        ))
                        .toList();

        return new YearDTO(
                year.getYearId(),
                year.getYearName(),
                courseDtos
        );
    }
}
