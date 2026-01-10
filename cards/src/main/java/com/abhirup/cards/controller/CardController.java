package com.abhirup.cards.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abhirup.cards.dto.CardDto;
import com.abhirup.cards.dto.CardsContactInfoDto;
import com.abhirup.cards.dto.ResponseDto;
import com.abhirup.cards.service.CardService;

import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping("cards")
public class CardController {
    
    private final CardService cardSrv;
    private final String buildVersion;
    private final CardsContactInfoDto cardsContacts;

    @Autowired
    public CardController(
        CardService cardSrv,
        @Value("${build.version}") String buildVersion,
        CardsContactInfoDto cardsContacts
    ) {
        this.cardSrv = cardSrv;
        this.buildVersion = buildVersion;
        this.cardsContacts = cardsContacts;
    }

    @GetMapping("/healthcheck")
    public ResponseEntity<String> healthcheck() {
        return ResponseEntity.ok().body("healthy");
    }

    @PostMapping
    public ResponseEntity<ResponseDto> create(
        @RequestParam
        @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile Number must be 10 digits")
        String mobileNo
    ) {
        cardSrv.createCard(mobileNo);
        return new ResponseEntity<>(
            ResponseDto.builder()
                .statusCode(HttpStatus.CREATED)
                .statusMsg("Card created")
                .build(),
            HttpStatus.CREATED
        );
    }

    @GetMapping("{mobileNo}")
    public ResponseEntity<CardDto> get(
        @PathVariable
        @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile Number must be 10 digits")
        String mobileNo
    ) {
        CardDto cd = cardSrv.fetchCardDetails(mobileNo);
        return new ResponseEntity<>(cd, HttpStatus.OK);
    }

    @GetMapping("/build-version")
    public ResponseEntity<String> getBuildVersion() {
        return ResponseEntity.ok().body(buildVersion);
    }

    @GetMapping("/contacts")
    public ResponseEntity<CardsContactInfoDto> getContacts() {
        return ResponseEntity.ok().body(cardsContacts);
    }
}
