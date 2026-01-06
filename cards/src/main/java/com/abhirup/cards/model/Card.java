package com.abhirup.cards.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@Table(
    name = "cards",
    indexes = {
        @Index(columnList = "mobile_no"),
        @Index(columnList = "card_no")
    }
)
public class Card extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cardId;

    @Column(unique = true, nullable = false)
    private String mobileNo;

    @Column(unique = true, nullable = false)
    private String cardNo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CardType cardType;

    @Column(nullable = false)
    private Integer totalLimit;

    @Column(nullable = false)
    private Integer amountUsed;

    @Column(nullable = false)
    private Integer availableAmount;
}
