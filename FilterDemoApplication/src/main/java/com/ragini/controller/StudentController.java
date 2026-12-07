package com.ragini.controller;

import com.ragini.dto.Student;
import com.ragini.dto.StudentResponseDto;
import com.ragini.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService ;

    public StudentController(StudentService studentService){

        this.studentService = studentService ;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody Student student){

       StudentResponseDto studentResponseDto = studentService.createStudent(student);
        return ResponseEntity.ok(studentResponseDto);

    }

}
