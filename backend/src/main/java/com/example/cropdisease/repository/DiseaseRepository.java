package com.example.cropdisease.repository;

import com.example.cropdisease.entity.Disease;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DiseaseRepository
        extends JpaRepository<Disease, Integer> {

}
