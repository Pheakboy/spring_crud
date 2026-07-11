package com.example.crud.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.crud.dto.TeacherRequestDto;
import com.example.crud.dto.TeacherResponseDto;
import com.example.crud.entity.Teacher;
import com.example.crud.repository.TeacherRepository;
import com.example.crud.service.TeacherSerice;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TeacherServiceImp implements TeacherSerice {

    private final TeacherRepository teacherRepository;

    // ── Helper: map Request DTO → Entity ─────────────────────────────────────

    private Teacher toEntity(TeacherRequestDto dto) {
        return Teacher.builder()
                .name(dto.getName())
                .subject(dto.getSubject())
                .salary(dto.getSalary())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .role(dto.getRole())
                .classroom(dto.getClassroom())
                .address(dto.getAddress())
                .gender(dto.getGender())
                .phoneNumber(dto.getPhoneNumber())
                .build();
    }

    // ── Helper: map Entity → Response DTO ────────────────────────────────────

    private TeacherResponseDto toResponseDto(Teacher teacher) {
        TeacherResponseDto response = new TeacherResponseDto();
        response.setName(teacher.getName());
        response.setSubject(teacher.getSubject());
        response.setSalary(teacher.getSalary());
        response.setEmail(teacher.getEmail());
        response.setPassword(teacher.getPassword());
        response.setRole(teacher.getRole());
        response.setClassroom(teacher.getClassroom());
        response.setAddress(teacher.getAddress());
        response.setGender(teacher.getGender());
        response.setPhoneNumber(teacher.getPhoneNumber());
        return response;
    }

    // ── CREATE ────────────────────────────────────────────────────────────────

    @Override
    public TeacherResponseDto create(TeacherRequestDto teacherRequestDto) {
        Teacher saved = teacherRepository.save(toEntity(teacherRequestDto));
        return toResponseDto(saved);
    }

    // ── CREATE BATCH ──────────────────────────────────────────────────────────

    @Override
    public List<TeacherResponseDto> createBatch(List<TeacherRequestDto> teacherRequestDtos) {
        List<Teacher> entities = teacherRequestDtos.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
        return teacherRepository.saveAll(entities).stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    // ── READ (single) ─────────────────────────────────────────────────────────

    @Override
    public TeacherResponseDto getById(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
        return toResponseDto(teacher);
    }

    // ── READ (all) ────────────────────────────────────────────────────────────

    @Override
    public List<TeacherResponseDto> getAll() {
        return teacherRepository.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    @Override
    public TeacherResponseDto update(Long id, TeacherRequestDto teacherRequestDto) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
        teacher.setName(teacherRequestDto.getName());
        teacher.setSubject(teacherRequestDto.getSubject());
        teacher.setSalary(teacherRequestDto.getSalary());
        teacher.setEmail(teacherRequestDto.getEmail());
        teacher.setPassword(teacherRequestDto.getPassword());
        teacher.setRole(teacherRequestDto.getRole());
        teacher.setClassroom(teacherRequestDto.getClassroom());
        teacher.setAddress(teacherRequestDto.getAddress());
        teacher.setGender(teacherRequestDto.getGender());
        teacher.setPhoneNumber(teacherRequestDto.getPhoneNumber());
        return toResponseDto(teacherRepository.save(teacher));
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @Override
    public void delete(Long id) {
        if (!teacherRepository.existsById(id)) {
            throw new RuntimeException("Teacher not found with id: " + id);
        }
        teacherRepository.deleteById(id);
    }
}
