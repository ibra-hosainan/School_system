package com.example.school_system.Services;

import com.example.school_system.Dto.YearAndCourse.YearAndCourseDTO;
import com.example.school_system.Dto.YearAndCourse.YearAndCourseInputDTO;
import com.example.school_system.Entity.Course;
import com.example.school_system.Entity.Year;
import com.example.school_system.Entity.YearAndCourse;
import com.example.school_system.Repositories.CourseRepository;
import com.example.school_system.Repositories.YearAndCourseRepository;
import com.example.school_system.Repositories.YearRepository;
import jakarta.persistence.EntityNotFoundException;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class YearAndCourseService {

    @Autowired
    private YearAndCourseRepository yearAndCourseRepository;
    @Autowired
    private YearRepository yearRepository;
    @Autowired
    private CourseRepository courseRepository;

    public List<YearAndCourseDTO> getAll(){
        return yearAndCourseRepository.findAll().stream()
                .map(this::mapToDTO)
                .toList();
    }

    public YearAndCourseDTO getById(Long id) {
        return yearAndCourseRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Link not found"));
    }

    public YearAndCourseDTO create(@NonNull YearAndCourseInputDTO inpuYearAndCourseInputDTOt) {
        Year year = yearRepository.findById(inpuYearAndCourseInputDTOt.yearId())
                .orElseThrow(() -> new RuntimeException("Year not found"));
        Course course = courseRepository.findById(inpuYearAndCourseInputDTOt.courseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        YearAndCourse yearAndCourse = new YearAndCourse();
        yearAndCourse.setYear(year);
        yearAndCourse.setCourse(course);

        return mapToDTO(yearAndCourseRepository.save(yearAndCourse));
    }

    public YearAndCourseDTO update(Long id, @NonNull YearAndCourseInputDTO input) {
        YearAndCourse yearAndCourse = yearAndCourseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Link not found"));

        Year year = yearRepository.findById(input.yearId()).get();
        Course course = courseRepository.findById(input.courseId()).get();

        yearAndCourse.setYear(year);
        yearAndCourse.setCourse(course);

        return mapToDTO(yearAndCourseRepository.save(yearAndCourse));
    }

    public void delete(Long id) {
        if (!yearAndCourseRepository.existsById(id)) {
            throw new EntityNotFoundException("Cannot delete: YearAndCourse link with ID " + id + " not found.");
        }
        yearAndCourseRepository.deleteById(id);
    }

    private YearAndCourseDTO mapToDTO(@NonNull YearAndCourse yearAndCourse) {
        return new YearAndCourseDTO(
                yearAndCourse.getId(),
                yearAndCourse.getYear().getYearId(),
                yearAndCourse.getYear().getYearName(),
                yearAndCourse.getCourse().getCourseId(),
                yearAndCourse.getCourse().getCourseName()
        );
    }


}
