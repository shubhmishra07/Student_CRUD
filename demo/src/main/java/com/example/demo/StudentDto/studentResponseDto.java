
package com.example.demo.StudentDto;

public class studentResponseDto {

    private long id;
    private String name;
    private int age;
    private long rollNo;
    private String email;

    public studentResponseDto() {

    }

    public studentResponseDto(long id, String name, int age, long rollNo, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
        this.email = email;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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
