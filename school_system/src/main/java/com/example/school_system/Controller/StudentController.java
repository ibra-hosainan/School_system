package com.example.school_system.Controller;


import com.example.school_system.Entity.Student;
import com.example.school_system.Services.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(name = "students API", description = "Operations related to students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    @Operation(summary = "Get all Student OR search by name student")
    public List<Student> getStudents(@RequestParam(required = false) String name) {
        return studentService.getAllStudents(name);
    }
    @GetMapping("/{id}")
    @Operation(summary = "Get Student by Id")
    public Student getById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new student")
    public Student create(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @PutMapping("/{id}")
    @Operation(summary = "update an student")
    public Student update(@PathVariable Long id, @RequestBody Student student) {

        Student existing = studentService.getStudentById(id);

        if (existing != null) {
            existing.setStudentName(student.getStudentName());
            return studentService.saveStudent(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an student")
    public void delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}
