package org.example.candidateservice.controller;

import org.example.candidateservice.entity.CandidateEntity;
import org.example.candidateservice.event.CandidateCreatedEvent;
import org.example.candidateservice.repository.CandidateRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

    private final CandidateRepository repository;
    private final KafkaTemplate<String, CandidateCreatedEvent> kafkaTemplate;

    public CandidateController(CandidateRepository repository,
                               KafkaTemplate<String, CandidateCreatedEvent> kafkaTemplate) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public CandidateEntity create(@RequestBody CandidateEntity candidate) {

        CandidateEntity saved = repository.save(candidate);

        CandidateCreatedEvent event = new CandidateCreatedEvent(
                saved.getId(),
                saved.getName(),
                saved.getGrade() != null ? saved.getGrade().name() : null,
                saved.getYearsOfExperience(),
                saved.getCurrentSalary()
        );

        kafkaTemplate.send("candidate-created", event);

        return saved;
    }

    @GetMapping("/{id}")
    public CandidateEntity get(@PathVariable Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));
    }
}
