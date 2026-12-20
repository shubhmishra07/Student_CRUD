package com.example.demo.StudentRepository;

import com.example.demo.StudentEntity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity , Long> {
    boolean existsByEmail(String email);
}
