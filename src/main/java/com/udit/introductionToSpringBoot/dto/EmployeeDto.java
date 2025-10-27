package com.udit.introductionToSpringBoot.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.udit.introductionToSpringBoot.anotations.EmployeeRoleValidate;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {
    private Long id;

    @NotBlank(message = "Required field missing : name")
    @Size(min = 3, max = 30)
    private String name;

    @NotNull(message = "Required field missing : dateOfJoining")
    @PastOrPresent
    private LocalDate dateOfJoining;

    @NotBlank(message = "Required field missing : email")
    @Email(message = "Email format is not correct")
    private String email;

    @NotNull(message="Required field missing : age")
    @Max(value = 80)
    @Min(value = 24)
    private Integer age;

    @NotBlank(message="Required field missing : role")
//    @Pattern(regexp = "^(ADMIN|USER)$", message = "role must be either ADMIN or USER")
    @EmployeeRoleValidate
    private String role;

    @Getter(onMethod_ = @__(@JsonProperty("isActive")))
    @Setter(onMethod_ = @__(@JsonProperty("isActive")))
    public boolean isActive;

    @Override
    public String toString() {
        return "EmployeeDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dateOfJoining=" + dateOfJoining +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", role='" + role + '\'' +
                ", isActive=" + isActive +
                '}';
    }


}
