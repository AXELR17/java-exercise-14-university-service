package com.devsenior.nluis.university.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.nluis.university.model.CreateProgramRequest;
import com.devsenior.nluis.university.model.Program;
import com.devsenior.nluis.university.service.ProgramService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/program")
public class ProgramController { //REST
    
    private final ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }
    
    @GetMapping("/faculty/{code}")
    public List<Program> getAllByFaculty(@PathVariable Long code) {
        return programService.getAllByFaculty(code);
    }

    @GetMapping("/{code}")
    public Program getByCode(@PathVariable Long code) {
        return programService.getByCode(code);
    }

    @PostMapping 
    public Program create(@RequestBody CreateProgramRequest program) {
        return programService.create(program);
    }

    @PutMapping("/{code}")
    public Program update(@PathVariable Long code, @RequestBody Program program) {
        return programService.update(code, program);
    }

    @PatchMapping("/{code}/{action}")
    public Program modifyActive(@PathVariable Long code, @PathVariable String action) {
        return programService.modifyActive(code, action);
    }

}
