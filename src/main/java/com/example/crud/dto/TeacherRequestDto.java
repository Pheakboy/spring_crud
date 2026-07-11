package com.example.crud.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherRequestDto {

    @NotBlank
    private String name;

    @NotBlank
    private String subject;
    
    @NotBlank
    private String salary;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String password;
    
    @NotBlank
    private String role;  

    @NotBlank
    private String classroom;

    @NotBlank
    private String address;

    @NotBlank
    private String gender;

    @NotBlank
    private String phoneNumber;
    
}
