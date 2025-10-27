package com.udit.introductionToSpringBoot.repositories;

import com.udit.introductionToSpringBoot.entities.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {
}
