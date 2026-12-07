package com.ragini.service;

import com.ragini.dto.Student;
import com.ragini.dto.StudentResponseDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public StudentResponseDto createStudent(Student student){

        System.out.println("Student Created !!!");

        StudentResponseDto responseDto = new StudentResponseDto() ;
        responseDto.setName(student.getName());
        responseDto.setMessage("Student is saved successfully !");

        return responseDto ;

//        System.out.println(student.getId());
//        System.out.println(student.getName());
//        System.out.println(student.getEmail());

    }
}
