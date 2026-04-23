package com.example.school_system.Controller;

import com.example.school_system.Entity.RegistersCourse;
import com.example.school_system.Services.RegistersCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registerscourse")
public class RegistersCourseController {

    @Autowired
    private RegistersCourseService registersCourseService;

    @GetMapping()
    public List<RegistersCourse> getAll(){
        return registersCourseService.getAllRegistersCourse();
    }

    @GetMapping("/{id}")
    public RegistersCourse getRegistersCourseById(@PathVariable Long id){

        return registersCourseService.getRegistersCourseById(id);
    }


    @PostMapping()
    public RegistersCourse create (@RequestBody RegistersCourse registersCourse) {

        return registersCourseService.saveRegistersCourse(registersCourse);
    }

    @PutMapping("/{id}")
    public RegistersCourse update (@PathVariable Long id, @RequestBody RegistersCourse registersCourse){

        RegistersCourse existing = registersCourseService.getRegistersCourseById(id);

        if (existing !=null){

            existing.setGrade(registersCourse.getGrade());
            existing.setClazz(registersCourse.getClazz());
            existing.setStudent(registersCourse.getStudent());
            registersCourseService.saveRegistersCourse(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        registersCourseService.deleteRegistersCourse(id);
    }

}
