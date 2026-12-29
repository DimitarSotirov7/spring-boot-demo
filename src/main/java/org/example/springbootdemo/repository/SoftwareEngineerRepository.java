package org.example.springbootdemo.repository;

import org.example.springbootdemo.model.SoftwareEngineer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SoftwareEngineerRepository extends JpaRepository<SoftwareEngineer, Integer> {

    Page<SoftwareEngineer> findByTechStack(String techStack, Pageable pageable);
}
