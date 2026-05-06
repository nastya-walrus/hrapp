package org.example.calculationservice.controller;

import org.example.calculationservice.entity.CalculationEntity;
import org.example.calculationservice.repository.CalculationRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculations")
public class CalculationController {

    private final CalculationRepository repository;

    public CalculationController(CalculationRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/{id}")
    public CalculationEntity get(@PathVariable String id) {
        return repository.findById(Integer.valueOf(id)).orElseThrow();
    }
}
