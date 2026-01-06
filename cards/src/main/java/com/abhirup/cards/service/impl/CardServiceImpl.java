package com.abhirup.cards.service.impl;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.abhirup.cards.constant.CardConstant;
import com.abhirup.cards.dao.CardRepository;
import com.abhirup.cards.dto.CardDto;
import com.abhirup.cards.exception.CardAlreadyExistsException;
import com.abhirup.cards.exception.ResourceNotFoundException;
import com.abhirup.cards.mapper.CardMapper;
import com.abhirup.cards.model.Card;
import com.abhirup.cards.service.CardService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepo;
    private final CardMapper cardMapper;

    @Override
    public void createCard(String mobileNo) {
        if (cardRepo.findByMobileNo(mobileNo).isPresent())
            throw new CardAlreadyExistsException("Card already registered with given mobileNumber "+mobileNo);
        cardRepo.save(generateCard(mobileNo));
    }

    private Card generateCard(String mobileNo) {
        Card c = new Card();
        long randomCardNumber = 100000000000L + new Random().nextInt(900000000);
        c.setCardNo(Long.toString(randomCardNumber));
        c.setMobileNo(mobileNo);
        c.setCardType(CardConstant.CREDIT_CARD);
        c.setTotalLimit(CardConstant.NEW_CARD_LIMIT);
        c.setAmountUsed(0);
        c.setAvailableAmount(CardConstant.NEW_CARD_LIMIT);
        return c;
    }

    @Override
    public CardDto fetchCardDetails(String mobileNo) {
        Card c = cardRepo.findByMobileNo(mobileNo).orElseThrow(
            () -> new ResourceNotFoundException("Cards", "mobileNo", mobileNo)
        );
        return cardMapper.mapToCardDto(c);
    }
    
}
