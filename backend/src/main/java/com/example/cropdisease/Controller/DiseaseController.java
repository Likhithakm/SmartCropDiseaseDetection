package com.example.cropdisease.Controller;

import com.example.cropdisease.entity.Disease;
import com.example.cropdisease.repository.DiseaseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class DiseaseController {

    @Autowired
    DiseaseRepository repo;

    @GetMapping("/diseases")
    public List<Disease> getDiseases() {

        return repo.findAll();
    }

    @PostMapping("/diseases")
    public Disease addDisease(
            @RequestBody Disease disease) {

        return repo.save(disease);
    }
}