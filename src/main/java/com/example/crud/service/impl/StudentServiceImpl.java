package com.example.crud.service.impl;

import com.example.crud.entity.Student;
import com.example.crud.exception.StudentNotFoundException;
import com.example.crud.repository.StudentRepository;
import com.example.crud.service.StudentService;
import com.example.crud.student.generated.CreateStudentRequest;
import com.example.crud.student.generated.UpdateStudentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    // ── CREATE ───────────────────────────────────────────────────────────────

    @Override
    public Student create(CreateStudentRequest request) {
        Student student = Student.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .major(request.getMajor())
                .gpa(request.getGpa())
                .build();
        return studentRepository.save(student);
    }

    // ── READ (single) ────────────────────────────────────────────────────────

    @Override
    public Student getById(long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student not found with id: " + id));
    }

    // ── READ (all) ───────────────────────────────────────────────────────────

    @Override
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    // ── UPDATE ───────────────────────────────────────────────────────────────

    @Override
    public Student update(UpdateStudentRequest request) {
        Student student = getById(request.getId());
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setMajor(request.getMajor());
        student.setGpa(request.getGpa());
        return studentRepository.save(student);
    }

    // ── DELETE ───────────────────────────────────────────────────────────────

    @Override
    public void delete(long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
}
