package org.example.calculationservice.repository;

import org.example.calculationservice.entity.CalculationEntity;
import org.springframework.data.repository.CrudRepository;

public interface CalculationRepository extends CrudRepository<CalculationEntity, Integer> {
}
