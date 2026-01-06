package com.abhirup.cards.service;

import com.abhirup.cards.dto.CardDto;

public interface CardService {

    void createCard(String mobileNo);

    CardDto fetchCardDetails(String mobileNo);
}