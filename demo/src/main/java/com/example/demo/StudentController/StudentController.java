package com.example.demo.StudentController;

import com.example.demo.StudentDto.studentRequestDto;
import com.example.demo.StudentDto.studentResponseDto;
import com.example.demo.StudentService.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    //create
    @PostMapping
    public studentResponseDto createStudent(@Valid @RequestBody studentRequestDto studentReqDto) {
        return studentService.createStudent(studentReqDto);
    }

    //read
    @GetMapping
    public List<studentResponseDto> getAllStudents() {
        return studentService.getAllStudents();
    }

    //read by id
    @GetMapping("/{id}")
    public studentResponseDto getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }

    //update
    @PutMapping("/{id}")
    public studentResponseDto updateStudent(@PathVariable Long id, @Valid @RequestBody studentRequestDto studentReqDto) {
        return studentService.updateStudent(id , studentReqDto);
    }

    //delete by id
    @DeleteMapping("/{id}")
    public void deleteStudentById(@PathVariable Long id){
        studentService.deleteStudentById(id);
    }

}
