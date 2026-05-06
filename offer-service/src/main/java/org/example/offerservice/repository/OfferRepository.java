package org.example.offerservice.repository;

import org.example.offerservice.entity.OfferEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OfferRepository extends MongoRepository<OfferEntity, String> {
}
