package com.devsenior.nluis.university.service;

import java.util.List;

import com.devsenior.nluis.university.model.Faculty;

public interface FacultyService {

    Faculty getByCode(Long code);

    Faculty save(Faculty faculty);

    Faculty update(Long code, Faculty faculty);

    void delete(Long code);

    List<Faculty> getAll();
    
}
