package com.example.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.crud.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    

}
