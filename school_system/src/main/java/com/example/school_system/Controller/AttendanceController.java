package com.example.school_system.Controller;

import com.example.school_system.Entity.Attendance;
import com.example.school_system.Services.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @GetMapping()
    public List<Attendance> getAllAttendance (){
        return attendanceService.getAllAttendance();
    }

    @GetMapping("/{id}")
    public Attendance getAttendanceById(@PathVariable Long id){
        return attendanceService.getAttendanceById(id);
    }

    @PostMapping()
    public Attendance create(@RequestBody Attendance attendance) {
      return attendanceService.saveAttendance(attendance) ;
    }

    @PutMapping("/{id}")
    public Attendance update (@PathVariable Long id,@RequestBody Attendance attendance) {
        Attendance existing = attendanceService.getAttendanceById(id);

        if (attendance != null) {
            existing.setDate(attendance.getDate());
            existing.setIs_present(attendance.getIs_present());
            attendanceService.saveAttendance(existing);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        attendanceService.deleteAttendance(id);
    }
}
