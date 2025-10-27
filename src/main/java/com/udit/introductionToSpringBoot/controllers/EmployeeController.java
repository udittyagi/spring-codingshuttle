package com.udit.introductionToSpringBoot.controllers;

import com.udit.introductionToSpringBoot.dto.EmployeeDto;
import com.udit.introductionToSpringBoot.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long employeeId) {
//        return employeeService
//                .getEmployeeById(employeeId)
//                .map(employeeDto -> ResponseEntity.ok(employeeDto))
//                .orElse(ResponseEntity.notFound().build());
        return new ResponseEntity<>(employeeService.getEmployeeById(employeeId), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<EmployeeDto> createNewEmployee(@RequestBody @Valid EmployeeDto employee) {
        return new ResponseEntity<>(employeeService.createEmployee(employee), HttpStatus.CREATED);
    }

    @PutMapping(path="/{employeeId}")
    public ResponseEntity<EmployeeDto> upsertEmployee(@RequestBody @Valid EmployeeDto employee, @PathVariable Long employeeId) {
        return ResponseEntity.ok(employeeService.upsertEmployee(employeeId, employee));
    }

    @PatchMapping(path="/{employeeId}")
    public ResponseEntity<EmployeeDto> partialUpdateEmployee(@RequestBody Map<String, Object> updates, @PathVariable Long employeeId) {
        EmployeeDto employee = employeeService.partialUpdateEmployee(employeeId, updates);
        if(employee == null) {
            return ResponseEntity.notFound().build();
        }

        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @DeleteMapping(path="/{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeById(@PathVariable Long employeeId) {
        boolean isDeleted = employeeService.deleteEmployee(employeeId);
        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return new  ResponseEntity<>(true, HttpStatus.OK);
    }
}
