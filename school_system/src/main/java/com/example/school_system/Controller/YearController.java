package com.example.school_system.Controller;

import com.example.school_system.Dto.Year.YearDTO;
import com.example.school_system.Dto.Year.YearInputDTO;
import com.example.school_system.Services.YearService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/year")
public class YearController {

    @Autowired
    private YearService yearService;

    @GetMapping
    public ResponseEntity<List<YearDTO>> getAll() {
        return ResponseEntity.ok(yearService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<YearDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(yearService.getById(id));
    }

    @PostMapping
    public ResponseEntity<YearDTO> create(@RequestBody YearInputDTO input) {
        return ResponseEntity.ok(yearService.create(input));
    }

    @PutMapping("/{id}")
    public ResponseEntity<YearDTO> update(@PathVariable Long id, @RequestBody YearInputDTO input) {
        return ResponseEntity.ok(yearService.update(id, input));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        yearService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
