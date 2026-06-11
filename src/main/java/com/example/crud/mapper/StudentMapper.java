package com.example.crud.mapper;

import com.example.crud.entity.Student;
import com.example.crud.student.generated.StudentType;
import org.springframework.stereotype.Component;

/**
 * Converts between the {@link Student} JPA entity and the JAXB-generated
 * {@link StudentType} used in SOAP responses.
 */
@Component
public class StudentMapper {

    /**
     * Maps a persisted {@link Student} entity to the shared SOAP {@link StudentType}.
     * Used directly for Get/Create/Update single-student responses (via JAXBElement)
     * and as list items in {@code GetAllStudentsResponse}.
     */
    public StudentType toStudentType(Student student) {
        StudentType type = new StudentType();
        type.setId(student.getId());
        type.setFirstName(student.getFirstName());
        type.setLastName(student.getLastName());
        type.setEmail(student.getEmail());
        type.setMajor(student.getMajor());
        type.setGpa(student.getGpa());
        return type;
    }
}
