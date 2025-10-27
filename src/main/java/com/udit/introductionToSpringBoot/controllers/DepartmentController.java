package com.udit.introductionToSpringBoot.controllers;

import com.udit.introductionToSpringBoot.dto.DepartmentDto;
import com.udit.introductionToSpringBoot.services.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public ResponseEntity<List<DepartmentDto>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @PostMapping
    public ResponseEntity<DepartmentDto> createDepartment(@RequestBody @Valid DepartmentDto departmentDto) {
        return new ResponseEntity<>(departmentService.createDepartment(departmentDto), HttpStatus.CREATED);
    }

    @GetMapping("/{departmentId}")
    public ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable Long departmentId) {
        return ResponseEntity.ok(departmentService.getDepartmentById(departmentId));
    }

    @PutMapping("/{departmentId}")
    public ResponseEntity<DepartmentDto> upsertDepartment(@PathVariable Long departmentId, @RequestBody @Valid DepartmentDto departmentDto) {
        return ResponseEntity.ok(departmentService.upsertDepartment(departmentId, departmentDto));
    }

    @PatchMapping("/{departmentId}")
    public ResponseEntity<DepartmentDto> partialUpdateDepartment(@PathVariable Long departmentId, @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(departmentService.partialUpdateDepartment(departmentId, updates));
    }

    @DeleteMapping("/{departmentId}")
    public ResponseEntity<Boolean> deleteDepartmentById(@PathVariable Long departmentId) {
        return ResponseEntity.ok(departmentService.deleteDepartmentById(departmentId));
    }
}

