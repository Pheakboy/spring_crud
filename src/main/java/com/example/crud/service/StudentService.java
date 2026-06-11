package com.example.crud.service;

import com.example.crud.entity.Student;
import com.example.crud.student.generated.CreateStudentRequest;
import com.example.crud.student.generated.UpdateStudentRequest;

import java.util.List;

public interface StudentService {

    /** Persist a new student and return the saved entity. */
    Student create(CreateStudentRequest request);

    /** Find a student by primary key; throws {@code StudentNotFoundException} if absent. */
    Student getById(long id);

    /** Return all students in the database. */
    List<Student> getAll();

    /** Update an existing student; throws {@code StudentNotFoundException} if absent. */
    Student update(UpdateStudentRequest request);

    /** Delete a student by primary key; throws {@code StudentNotFoundException} if absent. */
    void delete(long id);
}
