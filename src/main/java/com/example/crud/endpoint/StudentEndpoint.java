package com.example.crud.endpoint;

import com.example.crud.entity.Student;
import com.example.crud.mapper.StudentMapper;
import com.example.crud.service.StudentService;
import com.example.crud.student.generated.*;
import jakarta.xml.bind.JAXBElement;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

/**
 * Spring WS endpoint that handles all CRUD SOAP operations for Student.
 *
 * <p>Each method is mapped to an XML element defined in {@code student.xsd}
 * via the {@code http://example.com/student} namespace.
 * The auto-generated WSDL is available at {@code /ws/students.wsdl}.
 */
@Endpoint
@RequiredArgsConstructor
public class StudentEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/student";

    private final StudentService studentService;
    private final StudentMapper  studentMapper;

    // ObjectFactory is JAXB-generated — static so it is never injected by Spring.
    private static final ObjectFactory OBJECT_FACTORY = new ObjectFactory();

    // ── CREATE ───────────────────────────────────────────────────────────────

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateStudentRequest")
    @ResponsePayload
    public JAXBElement<StudentType> createStudent(
            @RequestPayload CreateStudentRequest request) {
        Student student = studentService.create(request);
        return OBJECT_FACTORY.createCreateStudentResponse(
                studentMapper.toStudentType(student));
    }

    // ── READ (single) ────────────────────────────────────────────────────────

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetStudentRequest")
    @ResponsePayload
    public JAXBElement<StudentType> getStudent(
            @RequestPayload GetStudentRequest request) {
        Student student = studentService.getById(request.getId());
        return OBJECT_FACTORY.createGetStudentResponse(
                studentMapper.toStudentType(student));
    }

    // ── READ (all) ───────────────────────────────────────────────────────────

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetAllStudentsRequest")
    @ResponsePayload
    public GetAllStudentsResponse getAllStudents(
            @RequestPayload GetAllStudentsRequest request) {
        List<StudentType> studentTypes = studentService.getAll().stream()
                .map(studentMapper::toStudentType)
                .toList();

        GetAllStudentsResponse response = new GetAllStudentsResponse();
        response.getStudent().addAll(studentTypes);
        return response;
    }

    // ── UPDATE ───────────────────────────────────────────────────────────────

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "UpdateStudentRequest")
    @ResponsePayload
    public JAXBElement<StudentType> updateStudent(
            @RequestPayload UpdateStudentRequest request) {
        Student student = studentService.update(request);
        return OBJECT_FACTORY.createUpdateStudentResponse(
                studentMapper.toStudentType(student));
    }

    // ── DELETE ───────────────────────────────────────────────────────────────

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DeleteStudentRequest")
    @ResponsePayload
    public DeleteStudentResponse deleteStudent(
            @RequestPayload DeleteStudentRequest request) {
        studentService.delete(request.getId());

        DeleteStudentResponse response = new DeleteStudentResponse();
        response.setMessage("Student with id " + request.getId()
                + " has been deleted successfully.");
        return response;
    }
}
