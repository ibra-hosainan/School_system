package com.example.school_system.Services;

import com.example.school_system.Entity.ClassEntity;
import com.example.school_system.Repositories.ClassEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassEntityService {

    @Autowired
    private ClassEntityRepository classEntityRepository;

    public List<ClassEntity> getAllClasses(){
        return classEntityRepository.findAll();
    }

    public ClassEntity getClassById (Long id){
        return classEntityRepository.findById(id).orElse(null);
    }

    public ClassEntity saveClass(ClassEntity classEntity){
        return classEntityRepository.save(classEntity);
    }

    public void deleteClass(Long id){
        classEntityRepository.deleteById(id);
    }

}
