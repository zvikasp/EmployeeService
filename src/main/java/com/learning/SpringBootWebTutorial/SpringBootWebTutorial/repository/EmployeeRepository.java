package com.learning.SpringBootWebTutorial.SpringBootWebTutorial.repository;

import com.learning.SpringBootWebTutorial.SpringBootWebTutorial.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
}
