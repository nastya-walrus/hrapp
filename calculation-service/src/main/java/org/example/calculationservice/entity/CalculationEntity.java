package org.example.calculationservice.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.math.BigDecimal;

@RedisHash("calculation")
public class CalculationEntity {

    @Id
    private String candidateId;

    private String grade;

    private Integer experience;

    private Double coefficient;

    private BigDecimal recommendedSalary;
}
