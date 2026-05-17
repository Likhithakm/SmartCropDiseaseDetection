package com.example.cropdisease.repository;

import com.example.cropdisease.entity.PredictionHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PredictionHistoryRepository
        extends JpaRepository<PredictionHistory, Integer> {

}