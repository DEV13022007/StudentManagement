package com.example01.demo01.controller;

import com.example01.demo01.dto.StudentDto;
import com.example01.demo01.dto.addStudentRequestDto;
import com.example01.demo01.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {


    private final StudentService studentService;


    @GetMapping
    public ResponseEntity<List<StudentDto> >getStudent(){
        return ResponseEntity.ok(studentService.getAllStudents());

    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto>getStudentById(@PathVariable Long id){
        return ResponseEntity.ok(studentService.getstudentById(id));

    }

    @PostMapping
    public ResponseEntity<StudentDto> newstudent (@RequestBody @Valid addStudentRequestDto addStudentRequestDto ){
      return ResponseEntity.status(HttpStatus.CREATED).body(studentService.creatnewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleestudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentService> UpdateStudent(@PathVariable Long id, @RequestBody @Valid addStudentRequestDto addStudentRequestDto){
        return ResponseEntity.ok(studentService.UpdateStudent(id,addStudentRequestDto));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<StudentService> UpdatePartilStudent(@PathVariable Long id, @RequestBody  Map<String , Objects> update){
        return ResponseEntity.ok((StudentService) studentService.UpdatePartilStudent(id,update));
    }


}
