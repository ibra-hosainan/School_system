package com.example.school_system.Controller;


import com.example.school_system.Entity.Teacher;
import com.example.school_system.Services.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @GetMapping()
    public List<Teacher> getAll() {
        return teacherService.getAllTeacher();
    }

    @GetMapping("/{id}")
   public Teacher getTeacherById( @PathVariable Long id) {
       return teacherService.getTeacherById(id);
    }

    @PostMapping()
    public Teacher create (@RequestBody Teacher teacher) {
       return teacherService.saveTeacher(teacher);
    }

    @PutMapping("/{id}")
    public Teacher update (@PathVariable Long id, @RequestBody Teacher teacher ){
       Teacher existing = teacherService.getTeacherById(id);

       if (existing !=null){
           existing.setTeacherName(teacher.getTeacherName());
           existing.setSubject(teacher.getSubject());
           return teacherService.saveTeacher(existing);

       }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteTeacherById(@PathVariable Long id){

        teacherService.deleteTeacher(id);
    }

}
