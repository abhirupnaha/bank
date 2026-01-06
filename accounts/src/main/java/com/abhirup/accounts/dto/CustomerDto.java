package com.abhirup.accounts.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class CustomerDto {
    @NotBlank(message = "customer name cannot be null or blank")
    @Size(min = 3, max = 35, message = "customer name must be between 3 and 35 characters")
    private String name;

    @Email(message = "customer email is not valid")
    @NotBlank(message = "customer email cannot be null or blank")
    @Size(max = 100, message = "customer email cannot be more than 100 characters long")
    private String email;

    @Pattern(regexp = "$|[0-9]{10}", message = "customer phone no must have 10 digits")
    private String mobileNo;
}
