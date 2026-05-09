package com.tss.spring_mappings.controller;

import com.tss.spring_mappings.dto.CourseCreateRequestDto;
import com.tss.spring_mappings.dto.CourseResponseDto;
import com.tss.spring_mappings.dto.InstructorCreateRequestDto;
import com.tss.spring_mappings.dto.InstructorResponseDto;
import com.tss.spring_mappings.entity.Instructor;
import com.tss.spring_mappings.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/studentApp/instructors")
public class InstructorController {
    @Autowired
    private InstructorService service;

    @PostMapping
    public ResponseEntity<InstructorResponseDto> addNewInstructor(@RequestBody InstructorCreateRequestDto requestDto){
        return ResponseEntity.ok(service.addNewInstructor(requestDto));
    }

    @GetMapping
    public ResponseEntity<List<InstructorResponseDto>> getAllInstructors(){
        return ResponseEntity.ok(service.getALlInstructors());
    }

    @GetMapping("/{chars}")
    public ResponseEntity<List<InstructorResponseDto>> getAllInstructorsWithNameStartingWith(@PathVariable String chars){
        return ResponseEntity.ok(service.getAllInstructorsNameStartingWith(chars));
    }

}
