package com.example.demo.StudentDto;

import jakarta.validation.constraints.*;


public class studentRequestDto {

    @NotBlank(message="name is required")
    @Size(min=3, max=50 , message = "name should be between 3 and 50 words")
    private String name;

    @Min(value = 1, message = "Age must be at least 1")
    @Max(value = 100, message = "Age cannot exceed 100")
    private int age;

    @Positive(message = "Roll number must be positive")
    private long rollNo;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String email;

    public studentRequestDto() {
    }

    public studentRequestDto(String name, int age, long rollNo, String email) {
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public long getRollNo() {
        return rollNo;
    }

    public void setRollNo(long rollNo) {
        this.rollNo = rollNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
