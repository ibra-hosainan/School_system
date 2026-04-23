package com.example.school_system.Controller;


import com.example.school_system.Entity.Grade;
import com.example.school_system.Services.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grade")
public class GradeController {

    @Autowired
    private GradeService gradeService;

    @GetMapping()
    public List <Grade> getAllGrades(){
        return gradeService.getAllGrades();
    }

    @GetMapping("/{id}")
    public Grade getGradeById(@PathVariable Long id) {
        return gradeService.getGradeById(id);
    }

    @PostMapping()
    public Grade create(@RequestBody Grade grade){
        return gradeService.saveGrade(grade);
    }

    @PutMapping("/{id}")
    public Grade updateGrade (@PathVariable Long id, @RequestBody Grade grade){

        Grade existing = gradeService.getGradeById(id);

        if(existing != null){
            existing.setGradeName(grade.getGradeName());
            gradeService.saveGrade(existing);
        }
        return  null;
    }

    @DeleteMapping("/{id}")
    public void deleteGrade(@PathVariable Long id){
        gradeService.deleteGrade(id);
    }

}
