package com.udit.introductionToSpringBoot.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="employees")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="id")
    private Long id;

    @Column(name="name")
    private String name;

    @Column(name="date_of_joining")
    private LocalDate dateOfJoining;

    @Column(name="email")
    private String email;

    @Column(name="is_active")
    public boolean isActive;

    @Column(name="age")
    private Integer age;

    @Column(name="role")
    private String role;

    @Override
    public String toString() {
        return "EmployeeEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dateOfJoining=" + dateOfJoining +
                ", email='" + email + '\'' +
                ", isActive=" + isActive +
                ", age=" + age +
                ", role='" + role + '\'' +
                '}';
    }
}
