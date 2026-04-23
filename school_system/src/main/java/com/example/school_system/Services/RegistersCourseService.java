package com.example.school_system.Services;

import com.example.school_system.Entity.RegistersCourse;
import com.example.school_system.Repositories.RegistersCourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistersCourseService {

    @Autowired
    private RegistersCourseRepository registersCourseRepository;

    public List<RegistersCourse> getAllRegistersCourse(){

        return registersCourseRepository.findAll();
    }

    public RegistersCourse getRegistersCourseById(Long id){
         return registersCourseRepository.findById(id).orElse(null);
    }

    public RegistersCourse saveRegistersCourse(RegistersCourse registersCourse){

        return registersCourseRepository.save(registersCourse);
    }

    public void deleteRegistersCourse(Long id){

         registersCourseRepository.deleteById(id);
    }

}


