package com.abhirup.accounts.dto;

import java.util.List;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;

/*
    record:-
    Behind the scene all fields are final.
    Java generated onnly getter method with name of field (no getXXX)
    methods like toString and equals() and hashCode() is generated
 */
@ConfigurationProperties(prefix = "accounts") // same prefix as in application.yaml
public record AccountsContactInfoDto(
    String message,
    Map<String, String> contactDetails,
    List<String> onCallSupport
) {
}