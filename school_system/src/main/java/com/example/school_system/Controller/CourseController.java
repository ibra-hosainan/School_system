package com.example.school_system.Controller;

import com.example.school_system.Entity.Course;
import com.example.school_system.Services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping()
    public List<Course> getAllCourse(){
        return courseService.getAllCourse();
    }

    @GetMapping("/{id}")
    public Course getCourseById (@PathVariable Long id){
        return courseService.getCourseById(id);
    }

    @PostMapping()
    public Course create (@RequestBody Course course){
        return courseService.saveCourse(course);
    }

    @PutMapping("/{id}")
    public Course update (@PathVariable Long id, @RequestBody Course course) {
        Course existing = courseService.getCourseById(id);

        if (existing !=null){
            existing.setCourseName(course.getCourseName());
            courseService.saveCourse(existing);
        }
        return null;

    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        courseService.deleteCourse(id);
    }

}
