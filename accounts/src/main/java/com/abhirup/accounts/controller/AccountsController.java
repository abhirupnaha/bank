package com.abhirup.accounts.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abhirup.accounts.dto.AccountsContactInfoDto;
import com.abhirup.accounts.dto.CustomerAccountDto;
import com.abhirup.accounts.dto.CustomerDto;
import com.abhirup.accounts.dto.ResponseDto;
import com.abhirup.accounts.service.AccountsService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

@RestController
// @RequiredArgsConstructor
@RequestMapping("accounts")
public class AccountsController {
    
    private final AccountsService accountsSrv;
    private final Environment environment;
    private final AccountsContactInfoDto accountsContactEnvironment;
    private final String buildVersion;

    @Autowired // optional
    public AccountsController(
        AccountsService aSrv,
        Environment envs,
        AccountsContactInfoDto aContact,
        @Value("${build.version}") String bv
    ) {
        accountsSrv = aSrv;
        environment = envs;
        accountsContactEnvironment = aContact;
        buildVersion = bv;
    }

    @GetMapping("/healthcheck")
    public ResponseEntity<String> healthcheck() {
        return new ResponseEntity<>("AccountsController working", HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ResponseDto> create(@RequestBody @Valid CustomerDto customerDto) {
        accountsSrv.createAccount(customerDto);
        return new ResponseEntity<>(
            ResponseDto.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .statusMsg(HttpStatus.CREATED.name())
                .build(),
            HttpStatus.CREATED
        );
    }

    @GetMapping("/mobile_no/{mobileNo}")
    public ResponseEntity<CustomerAccountDto> getByMobileNo (
        @PathVariable 
        @Pattern(regexp = "$|[0-9]{10}", message = "customer phone no must have 10 digits")
        String mobileNo
    ) {
        CustomerAccountDto c = accountsSrv.fetchCustomerAccount(mobileNo);
        return new ResponseEntity<>(c, HttpStatus.OK);
    }

    @DeleteMapping("/mobile_no/{mobileNo}")
    public ResponseEntity<ResponseDto> deleteByMobileNo(
        @PathVariable
        @Pattern(regexp = "$|[0-9]{10}", message = "customer phone no must have 10 digits")
        String mobileNo
    ) {
        accountsSrv.deleteAccount(mobileNo);
        return new ResponseEntity<>(
            ResponseDto.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .statusMsg(HttpStatus.OK.name())
                .build(),
            HttpStatus.OK
        );
    }

    @GetMapping("/build-version")
    public ResponseEntity<String> buildVersion() {
        return ResponseEntity.ok().body(buildVersion);
    }

    @GetMapping("/build-version-2")
    public ResponseEntity<String> buildVersion2() {
        return ResponseEntity.ok().body(buildVersion);
    }
    
    @GetMapping("/java-version")
    public ResponseEntity<String> javaVersion() {
        return ResponseEntity.ok().body(environment.getProperty("JAVA_HOME"));
    }

    @GetMapping("/contact")
    public ResponseEntity<AccountsContactInfoDto> getContact() {
        return ResponseEntity.ok().body(accountsContactEnvironment);
    }
}
