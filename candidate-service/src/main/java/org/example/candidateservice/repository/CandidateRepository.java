package org.example.candidateservice.repository;

import org.example.candidateservice.entity.CandidateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<CandidateEntity, Integer> {
}
