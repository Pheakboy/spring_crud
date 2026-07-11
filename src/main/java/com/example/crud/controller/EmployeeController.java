package com.example.crud.controller;

import com.example.crud.dto.EmployeeRequest;
import com.example.crud.dto.EmployeeResponse;
import com.example.crud.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // ── CREATE ───────────────────────────────────────────────────────────────

    @PostMapping
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody EmployeeRequest request) {
        EmployeeResponse response = employeeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ── CREATE (batch) ───────────────────────────────────────────────────────

    @PostMapping("/batch")
    public ResponseEntity<List<EmployeeResponse>> createBatch(
            @Valid @RequestBody List<EmployeeRequest> requests) {
        List<EmployeeResponse> responses = employeeService.createBatch(requests);
        return ResponseEntity.status(HttpStatus.CREATED).body(responses);
    }

    // ── READ (single) ────────────────────────────────────────────────────────

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getById(id));
    }

    // ── READ (all) ───────────────────────────────────────────────────────────

    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAll() {
        return ResponseEntity.ok(employeeService.getAll());
    }

    // ── UPDATE ───────────────────────────────────────────────────────────────

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> update(
            @PathVariable Long id,
            @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(employeeService.update(id, request));
    }

    // ── DELETE ───────────────────────────────────────────────────────────────

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
