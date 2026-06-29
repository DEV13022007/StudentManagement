package com.example01.demo01.service.implementation;

import com.example01.demo01.dto.StudentDto;
import com.example01.demo01.dto.addStudentRequestDto;
import com.example01.demo01.entity.Student;
import com.example01.demo01.repository.studentRepository;
import com.example01.demo01.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;


@Service
@RequiredArgsConstructor
public class studentserviceimplementation implements StudentService {

    private final studentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students=studentRepository.findAll();
        return students.stream().map(student -> modelMapper.map(student, StudentDto.class )).toList();

    }

    @Override
    public StudentDto getstudentById(Long id) {
        Student student= studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id"+id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto creatnewStudent(addStudentRequestDto addStudentRequestDto) {
        Student newstudent=modelMapper.map(addStudentRequestDto, Student.class);
        Student student=studentRepository.save(newstudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleestudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student not found with id"+id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentService UpdateStudent(Long id, addStudentRequestDto addStudentRequestDto) {
        Student student= studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id"+id));
        modelMapper.map(addStudentRequestDto,student);

        student= studentRepository.save(student);
        return modelMapper.map(student,StudentService.class);
    }

   @Override
    public Object UpdatePartilStudent(Long id, Map<String, Objects> update) {
       Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
        update.forEach((String field, Object value) -> {
           switch (field) {
               case "name":
                   student.setName((String) value);
                   break;
               case "email":
                   student.setEmail((String) value);
                   break;
               default:
                   throw new IllegalArgumentException("Field is not supported");
           }
       });

       Student savedStudent = studentRepository.save(student);
       return modelMapper.map(savedStudent, StudentDto.class);
    }


//    @Override
//
//    public Object UpdatePartilStudent(Long id, Map<String, Object> updates) {
//
//    }
}
