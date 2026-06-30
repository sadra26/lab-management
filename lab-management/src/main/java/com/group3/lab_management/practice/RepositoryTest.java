package com.group3.lab_management.practice;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryTest 
    extends JpaRepository<ModelTest, Long> {
    
}
