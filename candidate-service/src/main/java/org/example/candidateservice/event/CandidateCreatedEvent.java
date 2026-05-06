package org.example.candidateservice.event;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CandidateCreatedEvent {
    private Integer candidateId;
    private String name;
    private String grade;
    private Integer yearsOfExperience;
    private BigDecimal currentSalary;

    public CandidateCreatedEvent(Integer candidateId,
                                 String name,
                                 String grade,
                                 Integer yearsOfExperience,
                                 BigDecimal currentSalary) {
        this.candidateId = candidateId;
        this.name = name;
        this.grade = grade;
        this.yearsOfExperience = yearsOfExperience;
        this.currentSalary = currentSalary;
    }
}
