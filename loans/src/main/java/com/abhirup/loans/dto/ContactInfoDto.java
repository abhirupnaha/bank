package com.abhirup.loans.dto;

import java.util.List;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("accounts")
public record ContactInfoDto (
    String message,
    Map<String, String> contactDetails,
    List<String> onCallSupport
) {
}