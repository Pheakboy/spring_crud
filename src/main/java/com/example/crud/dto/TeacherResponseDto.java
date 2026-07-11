package com.example.crud.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherResponseDto {
    private String name;
    private String subject;
    private String salary;
    private String email;
    private String password;
    private String role;  
    private String classroom;
    private String address;
    private String gender;
    private String phoneNumber;
    
}
