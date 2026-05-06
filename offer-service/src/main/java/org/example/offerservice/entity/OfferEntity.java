package org.example.offerservice.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "offers")
public class OfferEntity {

    @Id
    private String id;

    private Integer recruiterId;
    private Integer candidateId;
    private Integer positionId;

    private BigDecimal salary;

    private LocalDateTime issued;

    private LocalDateTime expires;

    private Boolean isAccepted;

    private String description;
}
