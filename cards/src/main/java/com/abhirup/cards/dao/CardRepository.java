package com.abhirup.cards.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abhirup.cards.model.Card;


@Repository
public interface CardRepository extends JpaRepository<Card, Integer> {
    
    Optional<Card> findByMobileNo(String mobileNo);
}
