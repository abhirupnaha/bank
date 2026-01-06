package com.abhirup.cards.dto;

import com.abhirup.cards.model.CardType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CardDto {

    @NotBlank(message = "Mobile Number can not be a null or empty or blank")
    @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile Number must be 10 digits")
    private String mobileNo;
    
    @NotBlank(message = "Card number can not be a null or empty or blank")
    private String cardNo;

    @NotNull(message = "Card type can not be a null or empty or blank")
    private CardType cardType;

    @NotNull(message = "Total limit can not be a null")
    @PositiveOrZero(message = "Total limit must be a positive number")
    private Integer totalLimit;

    @NotNull(message = "Amount used can not be a null")
    @PositiveOrZero(message = "Amount used must be a positive number")
    private Integer amountUsed;

    @NotNull(message = "Avaiable amount can not be a null")
    @PositiveOrZero(message = "Avaiable amount must be a positive number")
    private Integer availableAmount;
}
