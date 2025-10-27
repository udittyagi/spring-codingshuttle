package com.udit.introductionToSpringBoot.services;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.udit.introductionToSpringBoot.dto.DepartmentDto;
import com.udit.introductionToSpringBoot.entities.DepartmentEntity;
import com.udit.introductionToSpringBoot.exceptions.ResourceNotFoundException;
import com.udit.introductionToSpringBoot.repositories.DepartmentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;
    private final ObjectMapper objectMapper;

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository, ModelMapper modelMapper, ObjectMapper objectMapper) {
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
        this.objectMapper = objectMapper;
    }

    public List<DepartmentDto> getAllDepartments() {
        List<DepartmentEntity> departments = departmentRepository.findAll();
        return  departments
                    .stream()
                    .map(department -> modelMapper.map(department, DepartmentDto.class))
                    .toList();
    }

    public DepartmentDto getDepartmentById(Long departmentId) {
        return departmentRepository
                .findById(departmentId)
                .map(department -> modelMapper.map(department, DepartmentDto.class))
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id : " + departmentId));
    }

    public DepartmentDto createDepartment(DepartmentDto departmentDto) {
        departmentDto.setId(null);
        DepartmentEntity newDepartment = modelMapper.map(departmentDto, DepartmentEntity.class);
        DepartmentEntity savedDepartment = departmentRepository.save(newDepartment);
        return modelMapper.map(savedDepartment, DepartmentDto.class);
    }

    public boolean isDepartmentExistById(Long departmentId) {
        return departmentRepository.existsById(departmentId);
    }

    public DepartmentDto upsertDepartment(Long departmentId, DepartmentDto departmentDto) {
        boolean isExist = isDepartmentExistById(departmentId);
        if(!isExist) {
            departmentDto.setId(null);
        } else {
            departmentDto.setId(departmentId);
        }
        DepartmentEntity updatedDepartment = modelMapper.map(departmentDto, DepartmentEntity.class);
        DepartmentEntity savedDepartment = departmentRepository.save(updatedDepartment);
        return modelMapper.map(savedDepartment, DepartmentDto.class);
    }

    public boolean deleteDepartmentById(Long departmentId) {
        return departmentRepository
                .findById(departmentId)
                .map(department -> {
                    departmentRepository.delete(department);
                    return true;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id : " + departmentId));
    }

    public DepartmentDto partialUpdateDepartment(Long departmentId,  Map<String, Object> updates) {
        return departmentRepository
                .findById(departmentId)
                .map(department -> {
                    try {
                        updates.remove("id");
                        updates.remove("createdAt");

                        objectMapper.updateValue(department, updates);
                        DepartmentEntity updatedDepartment = departmentRepository.save(department);

                        return modelMapper.map(updatedDepartment, DepartmentDto.class);
                    } catch (JsonMappingException e) {
                        throw new RuntimeException(e);
                    }
                })
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id : " + departmentId));
    }
}
