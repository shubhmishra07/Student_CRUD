package com.example.demo.StudentService;

import com.example.demo.Exception.StudentNotFoundException;
import com.example.demo.StudentDto.studentRequestDto;
import com.example.demo.StudentDto.studentResponseDto;
import com.example.demo.StudentEntity.StudentEntity;
import com.example.demo.StudentRepository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    //entity to response dto
    private studentResponseDto convertToResponse(StudentEntity student) {
        return new studentResponseDto(
                student.getId(),
                student.getName(),
                student.getAge(),
                student.getRollNo(),
                student.getEmail()
        );
    }

    // create
    public studentResponseDto createStudent(studentRequestDto studentReqDto) {

        if (studentRepository.existsByEmail(studentReqDto.getEmail())){
            throw new StudentNotFoundException(
                    "Email already exists" + studentReqDto.getEmail()
            );
        }

        StudentEntity student = new StudentEntity();

        student.setName(studentReqDto.getName());
        student.setAge(studentReqDto.getAge());
        student.setRollNo(studentReqDto.getRollNo());
        student.setEmail(studentReqDto.getEmail());

        StudentEntity savedStudent = studentRepository.save(student);

        return convertToResponse(savedStudent);
    }

    //read
    public List<studentResponseDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    //read by id
    public studentResponseDto getStudentById(Long id){
        StudentEntity student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException
                        ( "Student not found with id : " + id
                        )
                );
        return convertToResponse(student);
    }

    //update
    public studentResponseDto updateStudent(Long id , studentRequestDto studentReqDto) {
        StudentEntity student = studentRepository.findById(id).orElse(null);

        if (student == null) {
            return null;
        }

        student.setName(studentReqDto.getName());
        student.setAge(studentReqDto.getAge());
        student.setRollNo(studentReqDto.getRollNo());
        student.setEmail(studentReqDto.getEmail());

        StudentEntity updatedStudent = studentRepository.save(student);

        return convertToResponse(updatedStudent);
    }

    //delete
    public void deleteStudentById(Long id){
        studentRepository.deleteById(id);
    }
}
