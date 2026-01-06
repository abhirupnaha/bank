package com.abhirup.cards.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.abhirup.cards.dto.CardDto;
import com.abhirup.cards.model.Card;

@Mapper(componentModel = "spring")
public interface CardMapper {
    
    CardDto mapToCardDto(Card card);

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "cardId", ignore = true)
    Card mapToCard(CardDto cardDto);
}
