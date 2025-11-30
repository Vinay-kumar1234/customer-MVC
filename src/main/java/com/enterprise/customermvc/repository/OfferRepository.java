package com.enterprise.customermvc.repository;

import com.enterprise.customermvc.entity.Offer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OfferRepository extends JpaRepository<Offer, Long> {
    List<Offer> findByIsBlackFridayOfferTrue();
    List<Offer> findByIsActiveTrue();
}

