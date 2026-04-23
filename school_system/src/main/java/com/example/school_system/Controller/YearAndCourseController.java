package com.example.school_system.Controller;

import com.example.school_system.Dto.Year.YearDTO;
import com.example.school_system.Dto.Year.YearInputDTO;
import com.example.school_system.Dto.YearAndCourse.YearAndCourseDTO;
import com.example.school_system.Dto.YearAndCourse.YearAndCourseInputDTO;
import com.example.school_system.Entity.YearAndCourse;
import com.example.school_system.Services.YearAndCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/year-and-course")
public class YearAndCourseController {

    @Autowired
    private YearAndCourseService yearAndCourseService;

    @GetMapping()
    public ResponseEntity<List<YearAndCourseDTO>> getAll (){
        return ResponseEntity.ok(yearAndCourseService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<YearAndCourseDTO> getById (@PathVariable Long id){
        return ResponseEntity.ok(yearAndCourseService.getById(id));
    }

    @PostMapping()
    public ResponseEntity<YearAndCourseDTO> create(@RequestBody YearAndCourseInputDTO yearAndCourseInputDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(yearAndCourseService.create(yearAndCourseInputDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<YearAndCourseDTO> update(@PathVariable Long id, @RequestBody YearAndCourseInputDTO yearAndCourseInputDTO) {
        return ResponseEntity.ok(yearAndCourseService.update(id,yearAndCourseInputDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        System.out.println("===> Controller received request to delete ID: " + id);
        yearAndCourseService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
