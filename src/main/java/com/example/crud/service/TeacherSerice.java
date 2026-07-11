package com.example.crud.service;

import java.util.List;


import com.example.crud.dto.TeacherRequestDto;
import com.example.crud.dto.TeacherResponseDto;


public interface TeacherSerice {
    
    public TeacherResponseDto create(TeacherRequestDto teacherRequestDto);
    public List<TeacherResponseDto> createBatch(List<TeacherRequestDto> teacherRequestDtos);
    public TeacherResponseDto getById(Long id);
    public List<TeacherResponseDto> getAll();
    public TeacherResponseDto update(Long id, TeacherRequestDto teacherRequestDto);
    public void delete(Long id);


}
