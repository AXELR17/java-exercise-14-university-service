package com.devsenior.nluis.university.service;

import java.util.List;

import com.devsenior.nluis.university.model.CreateProgramRequest;
import com.devsenior.nluis.university.model.Program;

public interface ProgramService {

    List<Program> getAllByFaculty(Long code);

    Program getByCode(Long code);

    Program create(CreateProgramRequest program);

    Program modifyActive(Long code, String action);

    Program update(Long code, Program program);
    
}
