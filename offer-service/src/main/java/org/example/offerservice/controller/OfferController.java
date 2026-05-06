package org.example.offerservice.controller;

import org.example.offerservice.entity.OfferEntity;
import org.example.offerservice.repository.OfferRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/offers")
public class OfferController {

    private final OfferRepository repository;

    public OfferController(OfferRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/{id}")
    public OfferEntity get(@PathVariable String id) {
        return repository.findById(id).orElseThrow();
    }

    @GetMapping
    public List<OfferEntity> getAll() {
        return repository.findAll();
    }
}
