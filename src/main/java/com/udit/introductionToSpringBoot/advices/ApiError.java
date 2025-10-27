package com.udit.introductionToSpringBoot.advices;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.util.List;

// Data will generate getters, setters, toString, hasCode and all
@Data
// Builder is used to generate builder pattern
@Builder
public class ApiError {
    private HttpStatus status;
    private String message;
    private List<String> subErrors;
}
