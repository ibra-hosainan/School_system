package com.example.school_system.Controller;


import com.example.school_system.Entity.ClassEntity;
import com.example.school_system.Services.ClassEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classEntity")
public class ClassEntityController {

    @Autowired
    private ClassEntityService classEntityService;

    @GetMapping()
    public List<ClassEntity> getAllClass(){
       return classEntityService.getAllClasses();
    }

    @GetMapping("/{id}")
    public ClassEntity getClassById(@PathVariable Long id){
        return classEntityService.getClassById(id);
    }

    @PostMapping()
    public ClassEntity create (@RequestBody ClassEntity classEntity) {
        return  classEntityService.saveClass(classEntity);
    }

    @PutMapping("/{id}")
    public ClassEntity update(@PathVariable Long id, @RequestBody ClassEntity classEntity){

        ClassEntity existing = classEntityService.getClassById(id);
        if(existing !=null) {
            existing.setClassName(classEntity.getClassName());
            classEntityService.saveClass(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        classEntityService.deleteClass(id);
    }
}
