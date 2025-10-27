package com.udit.introductionToSpringBoot.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDto {
    private Long id;

    @NotBlank
    @Size(min=5, max = 30, message="title should be of length from 5 to 30")
    private String title;

    @NotNull(message = "Required property : isActive")
    @Getter(onMethod_ = @__(@JsonProperty("isActive")))
    @Setter(onMethod_ = @__(@JsonProperty("isActive")))
    private Boolean isActive;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime createdAt;

    @Override
    public String toString() {
        return "Department{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", isActive=" + isActive +
                ", createdAt=" + createdAt +
                '}';
    }
}
