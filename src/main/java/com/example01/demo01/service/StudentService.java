package com.example01.demo01.service;

import com.example01.demo01.dto.StudentDto;
import com.example01.demo01.dto.addStudentRequestDto;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getstudentById(Long id);

    StudentDto creatnewStudent(addStudentRequestDto addStudentRequestDto);

    void deleestudentById(Long id);


    StudentService UpdateStudent(Long id, addStudentRequestDto addStudentRequestDto);


    Object UpdatePartilStudent(Long id, Map<String, Objects> update);

}
