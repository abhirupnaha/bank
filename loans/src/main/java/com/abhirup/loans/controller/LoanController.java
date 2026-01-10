package com.abhirup.loans.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abhirup.loans.dto.ContactInfoDto;
import com.abhirup.loans.dto.LoanDto;
import com.abhirup.loans.dto.ResponseDto;
import com.abhirup.loans.service.LoanService;

import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanSrv;
    private final String buildVersion;
    private final Environment env;
    private final ContactInfoDto contactInfo;

    @Autowired
    public LoanController(
        LoanService ls,
        @Value("${build.version}") String bv,
        Environment env,
        ContactInfoDto contactInfo
    ) {
        loanSrv = ls;
        buildVersion = bv;
        this.env = env;
        this.contactInfo = contactInfo;
    }

    @GetMapping("/healthcheck")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok().body("healthy");
    }
    
    @PostMapping
    public ResponseEntity<ResponseDto> create(
        @RequestParam
        @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile Number must be 10 digits")
        String mobileNo
    ) {
        loanSrv.createLoan(mobileNo);
        return new ResponseEntity<>(
            new ResponseDto(
                HttpStatus.CREATED, 
                "loan created"
            ),
            HttpStatus.CREATED
        );
    }

    @PatchMapping
    public ResponseEntity<ResponseDto> payLoan (
        @RequestParam
        @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile Number must be 10 digits")
        String mobileNo,
        @RequestParam Integer amt
    ) {
        loanSrv.payLoan(mobileNo, amt);
        return new ResponseEntity<>(
            new ResponseDto(
                HttpStatus.OK, 
                "loan updated"
            ),
            HttpStatus.OK
        ); 
    }

    @GetMapping
    public ResponseEntity<LoanDto> getLoanDetails(
        @RequestParam
        @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile Number must be 10 digits")
        String mobileNo
    ) {
        return new ResponseEntity<>(
            loanSrv.fetchLoanDetails(mobileNo),
            HttpStatus.OK
        );
    }

    @GetMapping("/build-version")
    public ResponseEntity<String> getBuildVersion() {
        return new ResponseEntity<>(buildVersion, HttpStatus.OK);
    }

    @GetMapping("/message")
    public ResponseEntity<?> getMessage() {
        return new ResponseEntity<>(env.getProperty("accounts.message"), HttpStatus.OK);
    }

    @GetMapping("/details")
    public ResponseEntity<ContactInfoDto> getDetails() {
        return ResponseEntity.ok().body(contactInfo);
    }
}