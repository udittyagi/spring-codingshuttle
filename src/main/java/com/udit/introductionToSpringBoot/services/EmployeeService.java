package com.udit.introductionToSpringBoot.services;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.udit.introductionToSpringBoot.dto.EmployeeDto;
import com.udit.introductionToSpringBoot.entities.EmployeeEntity;
import com.udit.introductionToSpringBoot.exceptions.ResourceNotFoundException;
import com.udit.introductionToSpringBoot.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;
    private final ObjectMapper objectMapper;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper, ObjectMapper objectMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
        this.objectMapper = objectMapper;
    }

    public List<EmployeeDto> getAllEmployees() {
        List<EmployeeEntity> dbEmployees = employeeRepository.findAll();
        return dbEmployees.stream()
                .map(dbEmployee -> modelMapper.map(dbEmployee, EmployeeDto.class))
                .collect(Collectors.toList());
    }

//    public Optional<EmployeeDto> getEmployeeById(Long id) {
//        return employeeRepository
//                .findById(id)
//                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDto.class));
//    }

    public EmployeeDto getEmployeeById(Long id) {
        return employeeRepository
                .findById(id)
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDto.class))
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id : " + id));

    }

    public EmployeeDto createEmployee(EmployeeDto newEmployeeDto) {
        EmployeeEntity newEmployee = modelMapper.map(newEmployeeDto, EmployeeEntity.class);
        EmployeeEntity dbEmployee = employeeRepository.save(newEmployee);
        return modelMapper.map(dbEmployee, EmployeeDto.class);
    }

    public boolean isEmployeeExistById(Long employeeId) {
        return employeeRepository.existsById(employeeId);
    }

    // Upsert = update + insert
    public EmployeeDto upsertEmployee(Long employeeId, EmployeeDto employeeDto) {
        boolean isExist = isEmployeeExistById(employeeId);
        EmployeeEntity employeeEntity = modelMapper.map(employeeDto, EmployeeEntity.class);

        //In case employee does not exist we will create a new employee hence setting the id to null as id is Long
        if(isExist) {
            employeeEntity.setId(employeeId);
        } else {

            employeeEntity.setId(null);
        }

        EmployeeEntity savedEmployeeEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity, EmployeeDto.class);
    }


    public boolean deleteEmployee(Long employeeId) {
        boolean isExist = isEmployeeExistById(employeeId);
        if(!isExist) {
            throw new ResourceNotFoundException("Employee not found with id : " + employeeId);
        }
        employeeRepository.deleteById(employeeId);
        return true;
    }

    // This is not the preferred approach for patch, see below
    public EmployeeDto partialUpdateEmployeeUsingReflection(Long employeeId, Map<String, Object> updates) {
        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).orElse(null);
        if(employeeEntity == null) {
            throw new ResourceNotFoundException("Employee not found with id : " + employeeId);
        }

        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findField(EmployeeEntity.class, field);
            System.out.println("DEBUG :: FIELD " + fieldToBeUpdated + " :: " + field);
            if(fieldToBeUpdated != null) {
                fieldToBeUpdated.setAccessible(true);
                ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
            }

        });
        System.out.println("DEBUG :: " + employeeEntity);
        EmployeeEntity updatedEmployee = employeeRepository.save(employeeEntity);
        return modelMapper.map(updatedEmployee, EmployeeDto.class);
    }

    // Preferred approach for patch
    public EmployeeDto partialUpdateEmployee(Long employeeId, Map<String, Object> updates) {
       return employeeRepository
               .findById(employeeId)
               .map(employeeEntity -> {
                   try {
                       //Remove keys which we do not want to update
                       updates.remove("id");
                       updates.remove("dateOfJoining");

                       objectMapper.updateValue(employeeEntity, updates);
                       EmployeeEntity updatedEntity = employeeRepository.save(employeeEntity);

                       return modelMapper.map(updatedEntity, EmployeeDto.class);
                   } catch (JsonMappingException e) {
                       throw new RuntimeException(e);
                   }
               }).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id : " + employeeId));

    }
}
